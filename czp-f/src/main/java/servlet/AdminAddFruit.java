package servlet;

import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.Fruit;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.List;

import org.apache.commons.fileupload2.core.DiskFileItemFactory;
import org.apache.commons.fileupload2.core.FileItem;
import org.apache.commons.fileupload2.core.FileItemFactory;
import org.apache.commons.fileupload2.jakarta.JakartaServletFileUpload;

import dao.FruitsDao;

/**
 * Servlet implementation class AdminAddFruit
 */
@WebServlet(name="AdminAddFruit",urlPatterns="/AdminAddFruit")
public class AdminAddFruit extends HttpServlet {
	private static final long serialVersionUID = 1L;
	FruitsDao fruitsDao = new FruitsDao();
    /**
     * @see HttpServlet#HttpServlet()
     */
    public AdminAddFruit() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		Fruit fruit = new Fruit();
		// Check that we have a file upload request
		boolean isMultipart = JakartaServletFileUpload.isMultipartContent(request);
		// Configure a repository (to ensure a secure temp location is used)
		ServletContext servletContext = this.getServletConfig().getServletContext();
		File repository = (File) servletContext.getAttribute("jakarta.servlet.context.tempdir"); 
				
		// Create a factory for disk-based file items
		FileItemFactory factory = new DiskFileItemFactory.Builder().setFile(repository).get();

		// Create a new file upload handler
		JakartaServletFileUpload upload = new JakartaServletFileUpload(factory);

		// Parse the request
		List<FileItem> items = upload.parseRequest(request);
		for(FileItem item:items) {
            if(item.isFormField()) {
            	switch(item.getFieldName()) {
                case "name":
                	fruit.setName(item.getString(StandardCharsets.UTF_8));
                    break;
                case "price":
                	fruit.setPrice(Integer.parseInt(item.getString(StandardCharsets.UTF_8)));
                    break;
                case "intro":
                	fruit.setIntro(item.getString(StandardCharsets.UTF_8));
                    break;
                case "stock":
                	fruit.setStock(Integer.parseInt(item.getString(StandardCharsets.UTF_8)));
                    break;
            	}
            }else{
            	//获取上传文件的名字
            	String filename = item.getName();
            	//处理上传文件
            	if(filename==null || filename.equals(""))continue;
            	String fileName = item.getName();
                fileName = fileName.substring(fileName.lastIndexOf("."));
                fileName = "/"+new Date().getTime()+fileName;
                String path = this.getServletContext().getRealPath("/picture")+fileName;
                //创建文件
                File file = new File(path);
                file.createNewFile();
                //获得上传文件流
                InputStream in = item.getInputStream();
                //使用FileOutput Stream打开服务器端的上传文件
                FileOutputStream out = new FileOutputStream(path);
                //每次读取1字节
                byte[] buffer = new byte[1024];
                int len=0;
                while( (len=in.read(buffer))>0 ) {
                    out.write(buffer);
                }
                in.close();
                out.close();
                item.delete();
                fruit.setCover("/picture"+fileName);
            }
		}
		fruitsDao.insert(fruit);
		// 添加成功后的跳转
		response.sendRedirect("FruitsList");

	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
