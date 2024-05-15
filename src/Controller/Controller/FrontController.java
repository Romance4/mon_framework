package Controller.Controller;

import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class FrontController extends HttpServlet {
    private ArrayList<Class<?>> classes = new ArrayList<>();
    private boolean scanned = false;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        processRequest(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        processRequest(req, resp);
    }

   private void processRequest(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
    resp.setContentType("text/html;charset=UTF-8");
    PrintWriter out = resp.getWriter();
    String url = req.getRequestURI();
    String packageName = this.getInitParameter("Controller_Package");

    if (!scanned) {
        try {
            // Dossier où sont compilés tes .class
            String classesPath = "D:/NainaFrameWork/Test/bin"; // ou temp/classes si tu utilises un WAR temporaire
            classes = new ArrayList<>();
            File packageDir = new File(classesPath + "/" + packageName.replace('.', '/'));
            if(packageDir.exists() && packageDir.isDirectory()){
                for(File file : packageDir.listFiles()){
                    if(file.getName().endsWith(".class")){
                        String className = packageName + "." + file.getName().replace(".class","");
                        Class<?> clazz = Class.forName(className);
                        if(clazz.isAnnotationPresent(Annotation.Controller.class)){
                            classes.add(clazz);
                        }
                    }
                }
            }
            scanned = true;
        } catch (ClassNotFoundException e) {
            out.println("<p style='color:red;'>Erreur lors du scan des contrôleurs : " + e.getMessage() + "</p>");
            return;
        }
    }

    out.println("<h2>Bienvenue dans le test de Sprint 1</h2>");
    out.println("<p>URL : " + url + "</p>");
    out.println("<h3>Liste des contrôleurs annotés :</h3>");
    if (classes.isEmpty()) {
        out.println("<p>Aucun contrôleur trouvé dans le package <b>" + packageName + "</b>.</p>");
    } else {
        out.println("<ul>");
        for (Class<?> controller : classes) {
            out.println("<li>" + controller.getName() + "</li>");
        }
        out.println("</ul>");
    }
}

}