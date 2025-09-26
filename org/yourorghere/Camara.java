package org.yourorghere;

import com.sun.opengl.util.Animator;
import com.sun.opengl.util.j2d.TextRenderer;
import com.sun.opengl.util.texture.Texture;
import com.sun.opengl.util.texture.TextureIO;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Frame;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;
import java.awt.event.MouseWheelEvent;
import java.awt.event.MouseWheelListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.File;
import java.io.IOException;
import javax.media.opengl.GL;
import javax.media.opengl.GLAutoDrawable;
import javax.media.opengl.GLCanvas;
import javax.media.opengl.GLEventListener;
import javax.media.opengl.glu.GLU;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;



/**
 * Camara.java <BR>
 * author: Brian Paul (converted to Java by Ron Cemer and Sven Goethel) <P>
 *
 * This version is equal to Brian Paul's version 1.2 1999/10/21
 */
public class Camara implements GLEventListener, MouseListener, MouseMotionListener, MouseWheelListener, KeyListener  {
    
     public static int Flag=0, Flag1=0, Flag2;
    private static final JMenuBar jMenuBar= new JMenuBar();
    
    private static final JMenu jOriginal= new JMenu("Fondo1");
    private static final JMenu jMSonidoOn = new JMenu("Fondo 2");
    private static final JMenu jMSonidoOff = new JMenu("Fondo 3");
    private static final JMenu jMOriginal= new JMenu("Fondo 4");
    private static final JMenu cinco= new JMenu("Fondo 5");
    private static final JMenu SEIS= new JMenu("Fondo 6");
    private static final JMenu siete= new JMenu("Fondo 7");
   
    private static final JMenu jAcerca= new JMenu("Acerca de:");
    private static final JMenu jInstrucciones= new JMenu("Instrucciones:");
private float view_rotx = 0.01f;
    private float view_roty = 0.01f;
    private int oldMouseX;
    private int oldMouseY;
    boolean[] keys=new boolean[256]; //to know which key is pressed

    //position of stan in the window
    private static final float X_POSITION=0f;
    private static final float Y_POSITION=-0.08f;
    private static final float Z_POSITION=0f;
 
    Clip clip;
    public static Clip clipFondo;
    static String son1 = "src/sonido/1.wav";
    static String son2 = "src/sonido/2.wav";
    static String son3 = "src/sonido/3.wav";
    static String son4 = "src/sonido/4.wav";
    static String son5 = "src/sonido/5.wav";
    static String son6 = "src/sonido/6.wav";
    static String son7 = "src/sonido/7.wav";
    
    Texture tatras,tFrente,tDerecha,tIzquierda,tTecho,tSuelo;
       Texture tatras2,tFrente2,tDerecha2,tIzquierda2,tTecho2,tSuelo2;
        Texture tatras3,tFrente3,tDerecha3,tIzquierda3,tTecho3,tSuelo3;
         Texture tatras4,tFrente4,tDerecha4,tIzquierda4,tTecho4,tSuelo4;
         Texture tatras5,tFrente5,tDerecha5,tIzquierda5,tTecho5,tSuelo5;
         Texture tatras6,tFrente6,tDerecha6,tIzquierda6,tTecho6,tSuelo6;
    private double zoom = 10;
    
    private float rightM = 0;
    private float cont = 3;
    private float con1 =0;
    float rand = (float)(Math.random() * (3 - 0 + 1)) + 0;
    float rand2 = (float)(Math.random() * (3 - 0 + 1)) + 0;
    float rand3 = (float)(Math.random() * (3 - 0 + 1)) + 0;
    float rand4 = (float)(Math.random() * (3 - 0 + 1)) + 0;
      int randx = (int) ((Math.random() * (3 - -1 + 1)) + -1);
    int randx2 = (int) ((Math.random() * (3 - -1 + 1)) + -1);
    int vidas = 3;
    int recoger = 0;
    int juego = 1;
    int band=0;
    private int tiempo = 180;
    private TextRenderer textRenderer;
    private String text,text2;
    private String text1;
    
    public static void main(String[] args) {
        JFrame frame = new JFrame("Juego Keys (1,2,3,W,E)");
        GLCanvas canvas = new GLCanvas();
        
        jMenuBar.add(jOriginal);
        jMenuBar.add(jOriginal);
        jMenuBar.add(jMSonidoOn);
        jMenuBar.add(jMSonidoOff);
        jMenuBar.add(jMOriginal);
        jMenuBar.add(cinco);
        jMenuBar.add(SEIS);
        jMenuBar.add(siete);
        jMenuBar.add(jInstrucciones);
        jMenuBar.add(jAcerca);
        frame.setJMenuBar(jMenuBar);
        canvas.addGLEventListener(new Camara());
        
//        GLCanvas canvas1 = new GLCanvas();
//            canvas1.addGLEventListener(new Camara());

            // Crear la ventana principal
//            JFrame frame1 = new JFrame("OpenGL Text Renderer 3D");
//            frame1.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
//            frame1.setSize(400, 300);
//            frame1.getContentPane().add(canvas1);
//            frame1.setVisible(true);
        
        jAcerca.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jAcercaMouseClicked(evt);
            }   
        });
        jOriginal.addMouseListener(new java.awt.event.MouseAdapter(){
            public void mouseClicked(java.awt.event.MouseEvent evt){
                jOriginalMouseClicked(evt);
            };
        });
       jInstrucciones.addMouseListener(new java.awt.event.MouseAdapter(){
            public void mouseClicked(java.awt.event.MouseEvent evt){
                jInstruccionesMouseClicked(evt);
            };
        });
         
       jMSonidoOn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                 jOriginal2MouseClicked(evt);
            }   
        });
        jMSonidoOff.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jOriginal3MouseClicked(evt);
            }   
        });
         jMOriginal.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jOriginal4MouseClicked(evt);
            }   
        });
          cinco.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jOriginal5MouseClicked(evt);
            }   
        });
           SEIS.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jOriginal6MouseClicked(evt);
            }   
        });
            siete.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jOriginal7MouseClicked(evt);
            }   
        });
        
        
        frame.add(canvas);
        frame.setSize(1000, 800);
        final Animator animator = new Animator(canvas);
        frame.addWindowListener(new WindowAdapter() {

            @Override
            public void windowClosing(WindowEvent e) {
                // Run this on another thread than the AWT event queue to
                // make sure the call to Animator.stop() completes before
                // exiting
                new Thread(new Runnable() {

                    public void run() {
                        animator.stop();
                        System.exit(0);
                    }
                }).start();
            }
        });
        // Center frame
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
        animator.start();
        
        
    }

    public void init(GLAutoDrawable drawable) {
        // Use debug pipeline
        // drawable.setGL(new DebugGL(drawable.getGL()));

        GL gl = drawable.getGL();
        System.err.println("INIT GL IS: " + gl.getClass().getName());
       
        // Enable VSync
        gl.setSwapInterval(1);

       textRenderer = new TextRenderer(new Font("Arial", Font.BOLD, 16));
        textRenderer.setColor(Color.black);
        
        
        text1 = vidas +" VIDAS ";
        text2 = "Juego";
        
        
        
           float light_ambient[]={0.4f, 0.4f, 0.4f, 0.0f};
        float light_diffuse[]={0.3f, 0.3f, 0.3f, 1.0f};
        float light_specular[]={1.0f, 1.0f, 1.0f, 1.0f};
        float light_position[] = {1.0f,1.5f,1.0f,0.0f };
        
        gl.glLightfv(GL.GL_LIGHT0, GL.GL_AMBIENT, light_ambient, 0);
        gl.glLightfv(GL.GL_LIGHT0, GL.GL_DIFFUSE, light_diffuse, 0);
        gl.glLightfv(GL.GL_LIGHT0, GL.GL_SPECULAR, light_specular, 0);
        gl.glLightfv(GL.GL_LIGHT0, GL.GL_POSITION, light_position, 0);
        
        gl. glEnable(GL.GL_LIGHTING);
        gl.glEnable(GL.GL_LIGHT0);
        gl.glEnable(GL.GL_DEPTH_TEST);
        
        
        // Setup the drawing area and shading mode
        gl.glClearColor(0.9f, 0.9f, 0.9f, 0.9f); 
        gl.glShadeModel(GL.GL_SMOOTH); // try setting this to GL_FLAT and see what happens.
        
        
       
              
           
                try{
            File iAtras = new File("src/stages/1.jpg");
            tatras=TextureIO.newTexture(iAtras,true);
            File dere = new File("src/stages/2.jpg");
            tDerecha=TextureIO.newTexture(dere,true);
            File izq = new File("src/stages/1.jpg");
            tIzquierda=TextureIO.newTexture(izq,true);
            File frente = new File("src/stages/2.jpg");
            tFrente=TextureIO.newTexture(frente,true);
            File arriba = new File("src/stages/1.jpg");
            tTecho=TextureIO.newTexture(arriba,true);
            File abajo = new File("src/stages/s1.jpg");
            tSuelo=TextureIO.newTexture(abajo,true);
            
            
        }catch(IOException ex){
            System.out.println("Error en carga de imagen");
        
        }
             
                try{
            File iAtras2 = new File("src/stages/1/1.jpg");
            tatras2=TextureIO.newTexture(iAtras2,true);
            File dere2 = new File("src/stages/1/1.jpg");
            tDerecha2=TextureIO.newTexture(dere2,true);
            File izq2 = new File("src/stages/1/1.jpg");
            tIzquierda2=TextureIO.newTexture(izq2,true);
            File frente2 = new File("src/stages/1/1.jpg");
            tFrente2=TextureIO.newTexture(frente2,true);
            File arriba2 = new File("src/stages/1/1.jpg");
            tTecho2=TextureIO.newTexture(arriba2,true);
            File abajo2 = new File("src/stages/1/0.1.jpg");
            tSuelo2=TextureIO.newTexture(abajo2,true);
            
            
        }catch(IOException ex){
            System.out.println("Error en carga de imagen");
        
        
        }
     try{
            File iAtras2 = new File("src/stages/1/0.1.jpg");
            tatras3=TextureIO.newTexture(iAtras2,true);
            File dere2 = new File("src/stages/1/1.jpg");
            tDerecha3=TextureIO.newTexture(dere2,true);
            File izq2 = new File("src/stages/1/1.jpg");
            tIzquierda3=TextureIO.newTexture(izq2,true);
            File frente2 = new File("src/stages/1/1.jpg");
            tFrente3=TextureIO.newTexture(frente2,true);
            File arriba2 = new File("src/stages/1/0.1.jpg");
            tTecho3=TextureIO.newTexture(arriba2,true);
            File abajo2 = new File("src/stages/1/0.1.jpg");
            tSuelo3=TextureIO.newTexture(abajo2,true);
            
            
        }catch(IOException ex){
            System.out.println("Error en carga de imagen");
        
        
        }
        try{
            File iAtras2 = new File("src/stages/3/2.jpg");
            tatras4=TextureIO.newTexture(iAtras2,true);
            File dere2 = new File("src/stages/3/2.jpg");
            tDerecha4=TextureIO.newTexture(dere2,true);
            File izq2 = new File("src/stages/3/1.jpg");
            tIzquierda4=TextureIO.newTexture(izq2,true);
            File frente2 = new File("src/stages/3/1.jpg");
            tFrente4=TextureIO.newTexture(frente2,true);
            File arriba2 = new File("src/stages/3/s1.jpg");
            tTecho4=TextureIO.newTexture(arriba2,true);
            File abajo2 = new File("src/stages/3/s1.jpg");
            tSuelo4=TextureIO.newTexture(abajo2,true);
            
            
        }catch(IOException ex){
            System.out.println("Error en carga de imagen");
        
        
        }
          try{
            File iAtras2 = new File("src/stages/5/2.jpg");
            tatras5=TextureIO.newTexture(iAtras2,true);
            File dere2 = new File("src/stages/5/2.jpg");
            tDerecha5=TextureIO.newTexture(dere2,true);
            File izq2 = new File("src/stages/5/1.jpg");
            tIzquierda5=TextureIO.newTexture(izq2,true);
            File frente2 = new File("src/stages/5/1.jpg");
            tFrente5=TextureIO.newTexture(frente2,true);
            File arriba2 = new File("src/stages/5/s1.jpg");
            tTecho5=TextureIO.newTexture(arriba2,true);
            File abajo2 = new File("src/stages/5/s1.jpg");
            tSuelo5=TextureIO.newTexture(abajo2,true);
            
            
        }catch(IOException ex){
            System.out.println("Error en carga de imagen");
        
        
        }
            try{
            File iAtras2 = new File("src/stages/6/3.jpg");
            tatras6=TextureIO.newTexture(iAtras2,true);
            File dere2 = new File("src/stages/6/3.jpg");
            tDerecha6=TextureIO.newTexture(dere2,true);
            File izq2 = new File("src/stages/6/0.1.jpg");
            tIzquierda6=TextureIO.newTexture(izq2,true);
            File frente2 = new File("src/stages/6/0.1.jpg");
            tFrente6=TextureIO.newTexture(frente2,true);
            File arriba2 = new File("src/stages/6/1.jpg");
            tTecho6=TextureIO.newTexture(arriba2,true);
            File abajo2 = new File("src/stages/6/1.jpg");
            tSuelo6=TextureIO.newTexture(abajo2,true);
            
            
        }catch(IOException ex){
            System.out.println("Error en carga de imagen");
        
        
        }
             
               
               
               
        
        
        
         drawable.addMouseListener(this);
        drawable.addMouseMotionListener(this);
        drawable.addKeyListener(this);
        drawable.addMouseWheelListener(this);
    }

    public void reshape(GLAutoDrawable drawable, int x, int y, int width, int height) {
        GL gl = drawable.getGL();
        GLU glu = new GLU();

        if (height <= 0) { // avoid a divide by zero error!
        
            height = 1;
        }
        final float h = (float) width / (float) height;
        gl.glViewport(0, 0, width, height);
        gl.glMatrixMode(GL.GL_PROJECTION);
        gl.glLoadIdentity();
        glu.gluPerspective(45.0f, h, 1.0, 20.0);
        gl.glMatrixMode(GL.GL_MODELVIEW);
        gl.glLoadIdentity();
    }

    public void display(GLAutoDrawable drawable) {
        
        GL gl = drawable.getGL();
        GLU glu = new GLU();
        // Clear the drawing area
       gl.glClear(GL.GL_COLOR_BUFFER_BIT | GL.GL_DEPTH_BUFFER_BIT);
        gl.glMatrixMode(GL.GL_MODELVIEW);
        
        gl.glLoadIdentity();
        
        gl.glLoadIdentity();
        gl.glTranslatef(1.8f, 1.65f, -5.0f); // Ajusta la posición del texto en el espacio 3D

        textRenderer.begin3DRendering();
        textRenderer.draw3D(text1, 0.0f, 0.0f, 0.0f, 0.005f); // Coordenadas y escala del texto
        textRenderer.end3DRendering();
        gl.glLoadIdentity();
        gl.glTranslatef(1.8f, 1.55f, -5.0f); // Ajusta la posición del texto en el espacio 3D

        textRenderer.begin3DRendering();
        textRenderer.draw3D(text2, 0.0f, 0.0f, 0.0f, 0.005f); // Coordenadas y escala del texto
        textRenderer.end3DRendering();
        
        // Reset the current matrix to the "identity"
        gl.glLoadIdentity();
        glu.gluLookAt(0.1f,0.0f,zoom,// eye funcion de camara zoom + -  arriba abajo
                      0.0f,0f,0.0f,  // looking at
                      0.0f,0.0f,1f   // is up
                    );
        
        // Move the whole scene
        gl.glTranslatef(X_POSITION, Y_POSITION, Z_POSITION);
        gl.glRotatef(view_rotx,1.0f,0.0f,0.0f);
        gl.glRotatef(view_roty,0.0f,1.0f,0.0f);
        gl.glRotatef(90,0.0f,0.0f,1.0f);
        
        //we draw Stan in the window
        Objet obj = new Objet(); 
        Paimon paimon = new  Paimon();
        Objetos jerry = new Objetos();
        Caja caja = new Caja();
        Arbol arbol = new Arbol();
//        gl.glPushMatrix();
//        gl.glTranslatef(-4.0f, 0f, -1.0f);
//        arbol.arbol(gl);
//        gl.glPopMatrix();
        Pescado pez = new Pescado();
        Botella botella = new Botella();
        Bote bote = new Bote();
        
        
        switch (Flag) {
            case 1:
                
                
            
        
        gl.glPushMatrix();
        gl.glTranslatef(0.0f,0.0f,0.0f);
        obj.fondo(gl,glu,tatras);
        gl.glPopMatrix();
        gl.glFlush();
        
        gl.glPushMatrix();
        gl.glTranslatef(0.0f,0.0f,0.0f);
        gl.glRotatef(90,0.0f,1.0f,0.0f);
        obj.fondo(gl,glu,tDerecha);
        gl.glPopMatrix();
        gl.glFlush();
        
        gl.glPushMatrix();
        gl.glTranslatef(0.0f,0.0f,0.0f);
        gl.glRotatef(-90,0.0f,1.0f,0.0f);
        obj.fondo(gl,glu,tIzquierda);
        gl.glPopMatrix();
        gl.glFlush();
          
        gl.glPushMatrix();
        gl.glTranslatef(0.0f,0.0f,0.0f);
        gl.glRotatef(-90,1.0f,0.0f,0.0f);
        obj.fondo(gl,glu,tSuelo);
        gl.glPopMatrix();
        gl.glFlush();
        
        gl.glPushMatrix();
        gl.glTranslatef(0.0f,0.0f,0.0f);
        gl.glRotatef(90,1.0f,0.0f,0.0f);
        obj.fondo(gl,glu,tTecho);
        gl.glPopMatrix();
        gl.glFlush();
        
        gl.glPushMatrix();
        gl.glTranslatef(0.0f,0.0f,0.0f);
        gl.glRotatef(-180,1.0f,0.0f,0.0f);
        obj.fondo(gl,glu,tFrente);
        gl.glPopMatrix();
        gl.glFlush();
        
        
        break;
        
        case 2:
        
        gl.glPushMatrix();
        gl.glScaled(1.0f,0.9f,0.5f);
        gl.glTranslatef(0.0f,0.0f,0.0f);
        obj.fondo(gl, glu,tTecho2);
        gl.glPopMatrix();
        gl.glFlush();
        
        gl.glPushMatrix();
        gl.glScaled(1.0f,0.9f,0.5f);
        gl.glTranslatef(0.0f,0.0f,0.0f);
        gl.glRotatef(-90,1.0f,0.0f,0.0f);
        obj.fondo(gl, glu, tSuelo2);
        gl.glPopMatrix();
        gl.glFlush();
        
        gl.glPushMatrix();
        gl.glScaled(1.0f,0.9f,0.5f);
        gl.glTranslatef(0.0f,0.0f,0.0f);
        gl.glRotatef(90,1.0f,0.0f,0.0f);
        obj.fondo(gl, glu, tatras2);
        gl.glPopMatrix();
        gl.glFlush();
        
        gl.glPushMatrix();
        gl.glScaled(1.0f,0.9f,0.5f);
        gl.glTranslatef(0.0f,0.0f,0.0f);
        gl.glRotatef(90,0.0f,1.0f,0.0f);
        obj.fondo(gl, glu, tIzquierda2);
        gl.glPopMatrix();
        gl.glFlush();
        
        gl.glPushMatrix();
        gl.glScaled(1.0f,0.9f,0.5f);
        gl.glTranslatef(0.0f,0.0f,0.0f);
        gl.glRotatef(-90,0.0f,1.0f,0.0f);
        obj.fondo(gl, glu, tDerecha2);
        gl.glPopMatrix();
        gl.glFlush();
        
        gl.glPushMatrix();
        gl.glScaled(2.0f,1.5f,0.1f);
        gl.glTranslatef(-1.0f,-1.0f,40.0f);
        gl.glRotatef(0,0.0f,0.0f,1.0f);
        obj.fondo(gl, glu, tFrente2);
        gl.glPopMatrix();
        gl.glFlush();
            break;
             case 3:
        
        gl.glPushMatrix();
        gl.glScaled(1.0f,0.9f,0.5f);
        gl.glTranslatef(0.0f,0.0f,0.0f);
        obj.fondo(gl, glu,tTecho3);
        gl.glPopMatrix();
        gl.glFlush();
        
        gl.glPushMatrix();
        gl.glScaled(1.0f,0.9f,0.5f);
        gl.glTranslatef(0.0f,0.0f,0.0f);
        gl.glRotatef(-90,1.0f,0.0f,0.0f);
        obj.fondo(gl, glu, tSuelo3);
        gl.glPopMatrix();
        gl.glFlush();
        
        gl.glPushMatrix();
        gl.glScaled(1.0f,0.9f,0.5f);
        gl.glTranslatef(0.0f,0.0f,0.0f);
        gl.glRotatef(90,1.0f,0.0f,0.0f);
        obj.fondo(gl, glu, tatras2);
        gl.glPopMatrix();
        gl.glFlush();
        
        gl.glPushMatrix();
        gl.glScaled(1.0f,0.9f,0.5f);
        gl.glTranslatef(0.0f,0.0f,0.0f);
        gl.glRotatef(90,0.0f,1.0f,0.0f);
        obj.fondo(gl, glu, tIzquierda2);
        gl.glPopMatrix();
        gl.glFlush();
        
        gl.glPushMatrix();
        gl.glScaled(1.0f,0.9f,0.5f);
        gl.glTranslatef(0.0f,0.0f,0.0f);
        gl.glRotatef(-90,0.0f,1.0f,0.0f);
        obj.fondo(gl, glu, tDerecha2);
        gl.glPopMatrix();
        gl.glFlush();
        
        gl.glPushMatrix();
        gl.glScaled(2.0f,1.5f,0.1f);
        gl.glTranslatef(-1.0f,-1.0f,40.0f);
        gl.glRotatef(0,0.0f,0.0f,1.0f);
        obj.fondo(gl, glu, tFrente2);
        gl.glPopMatrix();
        gl.glFlush();
            break;
                  case 4:
        
        gl.glPushMatrix();
        gl.glScaled(1.0f,0.9f,0.5f);
        gl.glTranslatef(0.0f,0.0f,0.0f);
        obj.fondo(gl, glu,tTecho4);
        gl.glPopMatrix();
        gl.glFlush();
        
        gl.glPushMatrix();
        gl.glScaled(1.0f,0.9f,0.5f);
        gl.glTranslatef(0.0f,0.0f,0.0f);
        gl.glRotatef(-90,1.0f,0.0f,0.0f);
        obj.fondo(gl, glu, tSuelo4);
        gl.glPopMatrix();
        gl.glFlush();
        
        gl.glPushMatrix();
        gl.glScaled(1.0f,0.9f,0.5f);
        gl.glTranslatef(0.0f,0.0f,0.0f);
        gl.glRotatef(90,1.0f,0.0f,0.0f);
        obj.fondo(gl, glu, tatras4);
        gl.glPopMatrix();
        gl.glFlush();
        
        gl.glPushMatrix();
        gl.glScaled(1.0f,0.9f,0.5f);
        gl.glTranslatef(0.0f,0.0f,0.0f);
        gl.glRotatef(90,0.0f,1.0f,0.0f);
        obj.fondo(gl, glu, tIzquierda4);
        gl.glPopMatrix();
        gl.glFlush();
        
        gl.glPushMatrix();
        gl.glScaled(1.0f,0.9f,0.5f);
        gl.glTranslatef(0.0f,0.0f,0.0f);
        gl.glRotatef(-90,0.0f,1.0f,0.0f);
        obj.fondo(gl, glu, tDerecha4);
        gl.glPopMatrix();
        gl.glFlush();
        
        gl.glPushMatrix();
        gl.glScaled(2.0f,1.5f,0.1f);
        gl.glTranslatef(-1.0f,-1.0f,40.0f);
        gl.glRotatef(0,0.0f,0.0f,1.0f);
        obj.fondo(gl, glu, tFrente4);
        gl.glPopMatrix();
        gl.glFlush();
            
            
                     case 5:
        
        gl.glPushMatrix();
        gl.glScaled(1.0f,0.9f,0.5f);
        gl.glTranslatef(0.0f,0.0f,0.0f);
        obj.fondo(gl, glu,tTecho5);
        gl.glPopMatrix();
        gl.glFlush();
        
        gl.glPushMatrix();
        gl.glScaled(1.0f,0.9f,0.5f);
        gl.glTranslatef(0.0f,0.0f,0.0f);
        gl.glRotatef(-90,1.0f,0.0f,0.0f);
        obj.fondo(gl, glu, tSuelo5);
        gl.glPopMatrix();
        gl.glFlush();
        
        gl.glPushMatrix();
        gl.glScaled(1.0f,0.9f,0.5f);
        gl.glTranslatef(0.0f,0.0f,0.0f);
        gl.glRotatef(90,1.0f,0.0f,0.0f);
        obj.fondo(gl, glu, tatras5);
        gl.glPopMatrix();
        gl.glFlush();
        
        gl.glPushMatrix();
        gl.glScaled(1.0f,0.9f,0.5f);
        gl.glTranslatef(0.0f,0.0f,0.0f);
        gl.glRotatef(90,0.0f,1.0f,0.0f);
        obj.fondo(gl, glu, tIzquierda5);
        gl.glPopMatrix();
        gl.glFlush();
        
        gl.glPushMatrix();
        gl.glScaled(1.0f,0.9f,0.5f);
        gl.glTranslatef(0.0f,0.0f,0.0f);
        gl.glRotatef(-90,0.0f,1.0f,0.0f);
        obj.fondo(gl, glu, tDerecha5);
        gl.glPopMatrix();
        gl.glFlush();
        
        gl.glPushMatrix();
        gl.glScaled(2.0f,1.5f,0.1f);
        gl.glTranslatef(-1.0f,-1.0f,40.0f);
        gl.glRotatef(0,0.0f,0.0f,1.0f);
        obj.fondo(gl, glu, tFrente5);
        gl.glPopMatrix();
        gl.glFlush();
        
            break;
                         case 6:
        
        gl.glPushMatrix();
        gl.glScaled(1.0f,0.9f,0.5f);
        gl.glTranslatef(0.0f,0.0f,0.0f);
        obj.fondo(gl, glu,tTecho6);
        gl.glPopMatrix();
        gl.glFlush();
        
        gl.glPushMatrix();
        gl.glScaled(1.0f,0.9f,0.5f);
        gl.glTranslatef(0.0f,0.0f,0.0f);
        gl.glRotatef(-90,1.0f,0.0f,0.0f);
        obj.fondo(gl, glu, tSuelo6);
        gl.glPopMatrix();
        gl.glFlush();
        
        gl.glPushMatrix();
        gl.glScaled(1.0f,0.9f,0.5f);
        gl.glTranslatef(0.0f,0.0f,0.0f);
        gl.glRotatef(90,1.0f,0.0f,0.0f);
        obj.fondo(gl, glu, tatras6);
        gl.glPopMatrix();
        gl.glFlush();
        
        gl.glPushMatrix();
        gl.glScaled(1.0f,0.9f,0.5f);
        gl.glTranslatef(0.0f,0.0f,0.0f);
        gl.glRotatef(90,0.0f,1.0f,0.0f);
        obj.fondo(gl, glu, tIzquierda6);
        gl.glPopMatrix();
        gl.glFlush();
        
        gl.glPushMatrix();
        gl.glScaled(1.0f,0.9f,0.5f);
        gl.glTranslatef(0.0f,0.0f,0.0f);
        gl.glRotatef(-90,0.0f,1.0f,0.0f);
        obj.fondo(gl, glu, tDerecha6);
        gl.glPopMatrix();
        gl.glFlush();
        
        gl.glPushMatrix();
        gl.glScaled(2.0f,1.5f,0.1f);
        gl.glTranslatef(-1.0f,-1.0f,40.0f);
        gl.glRotatef(0,0.0f,0.0f,1.0f);
        obj.fondo(gl, glu, tFrente6);
        gl.glPopMatrix();
        gl.glFlush();
        
            break;
                             case 7:
        
       
            break;
                      
              
        }  
        
       
        
        switch(Flag2){
            case 1:
              gl.glPushMatrix();
         switch (juego){
             case 1: 
                    cont -=0.05;
                    gl.glTranslatef(rightM,0.0f,0.0f);
                    jerry.draw_jerry(gl, keys ['A'], keys ['S'],keys ['D'],keys ['F'],keys ['G'],keys ['Z'],keys ['X']);
                    gl.glPopMatrix();
                    if( cont>-1.5&&cont<0.9&&(rightM>rand-0.5&&rightM<rand+0.5||rightM>rand2&&rightM<rand2+.5)){
                    recoger++;
                    cont = -3;
                   }
                    if(recoger == 3){
                        JOptionPane.showMessageDialog(null, "Ganaste pasas nivel 2");
                       recoger = 0;
                       juego =2;
                       
                    }
                    if(cont > -3){
                       gl.glPushMatrix();
                       gl.glTranslatef(rand,cont,0.0f);    
                       gl.glScalef(0.2f, 0.2f, 0.2f);
                           arbol.arbol(gl);
                       gl.glPopMatrix();
                       gl.glPushMatrix();
                       gl.glTranslatef(rand2,cont,0.0f);      
                       gl.glScalef(0.2f, 0.2f, 0.2f);    
                       arbol.arbol(gl);  
                       gl.glPopMatrix();
                      }else{      
                       rand = (float)(Math.random() * (3 - 0 + 1)) + 0;
                       rand2 = (float)(Math.random() * (3 - 0 + 1)) + 0;
                       rand3 = (float)(Math.random() * (3 - 0 + 1)) + 0;
                       rand4 = (float)(Math.random() * (3 - 0 + 1)) + 0;
                       cont = 3;
                       } 
             break;
             case 2:
                  cont -=0.05;
                    gl.glTranslatef(rightM,0.0f,0.0f);
                    jerry.draw_jerry(gl, keys ['A'], keys ['S'],keys ['D'],keys ['F'],keys ['G'],keys ['Z'],keys ['X']);
                    gl.glPopMatrix();
                    if( cont>-1.5&&cont<0.9&&(rightM>rand-0.5&&rightM<rand+0.5||rightM>rand2&&rightM<rand2+.5)){
                    vidas--;
                    cont = -3;
                   }
                    if(vidas == 0){
                        JOptionPane.showMessageDialog(null, "Perdiste");
                       vidas = 3;
                       
                    }
                     if(band == 6){
                        JOptionPane.showMessageDialog(null, "Ganaste, Pasas nivel 3");
                        juego = 3;
                    }
                    if(cont > -3){
                       gl.glPushMatrix();
                       gl.glTranslatef(rand,cont,0.0f);    
                       gl.glScalef(0.2f, 0.2f, 0.2f);
                           arbol.arbol(gl);
                       gl.glPopMatrix();
                       gl.glPushMatrix();
                       gl.glTranslatef(rand2,cont,0.0f);      
                       gl.glScalef(0.2f, 0.2f, 0.2f);    
                       arbol.arbol(gl);  
                       gl.glPopMatrix();
                      }else{      
                       rand = (float)(Math.random() * (3 - 0 + 1)) + 0;
                       rand2 = (float)(Math.random() * (3 - 0 + 1)) + 0;
                       rand3 = (float)(Math.random() * (3 - 0 + 1)) + 0;
                       rand4 = (float)(Math.random() * (3 - 0 + 1)) + 0;
                       cont = 3;
                       band ++;
                       } 
             break;
             case 3:
                  cont -=0.05;
                    gl.glTranslatef(-2.8f,rightM,0.0f);
                    jerry.draw_jerry(gl, keys ['A'], keys ['S'],keys ['D'],keys ['F'],keys ['G'],keys ['Z'],keys ['X']);
                    gl.glPopMatrix();
                    if( cont<-2.2&&cont>-2.8&&(rightM>randx-0.5&&rightM<randx+0.5||rightM>randx2&&rightM<randx2+.5)){
                        vidas--;
                        cont = -4;
  
                    }
                    if(vidas == 0){
                        JOptionPane.showMessageDialog(null, "Perdiste");
                        vidas = 3;
                    }   
                     if(band == 6){
                        JOptionPane.showMessageDialog(null, "Ganaste, Terminaste el juego");
                        juego = 3;
                    }
                    if(cont > -4){
                        gl.glPushMatrix();
                        gl.glTranslatef(cont,randx,0.0f);    
                        gl.glScalef(0.2f, 0.2f, 0.2f);
                        arbol.arbol(gl);
                        gl.glPopMatrix();
                        gl.glPushMatrix();
                        gl.glTranslatef(cont,randx2,0.0f);      
                        gl.glScalef(0.2f, 0.2f, 0.2f);    
                        arbol.arbol(gl);  
                        gl.glPopMatrix();
                        }else{      
                        randx = (int) ((Math.random() * (3 - (-1) + 1)) + (-1));
                        randx2 = (int) ((Math.random() * (3 - (-1) + 1)) + (-1));
                        rand3 = (float)(Math.random() * (3 - 0 + 1)) + 0;
                        rand4 = (float)(Math.random() * (3 - 0 + 1)) + 0;
                        cont = 3;
                        band ++;
                          }     
                    
        }
                break;
                 case 2:
                 gl.glPushMatrix();        
             gl.glPushMatrix();
         switch (juego){
             case 1: 
                    cont -=0.05;
                    gl.glTranslatef(rightM,0.0f,0.0f);
                    gl.glRotatef(-35,1.0f,0.0f,0.0f);
                     obj.draw_stan(gl, keys ['A'], keys ['S'], keys ['D'],true,keys ['G'],keys ['Z'],keys ['X']);
                   gl.glPopMatrix();
                    if( cont>-1.5&&cont<0.9&&(rightM>rand-0.5&&rightM<rand+0.5||rightM>rand2&&rightM<rand2+.5)){
                    recoger++;
                    cont = -3;
                   }
                    if(recoger == 3){
                        JOptionPane.showMessageDialog(null, "Ganaste pasas nivel 2");
                       recoger = 0;
                       juego =2;
                       
                    }
                    if(cont > -3){
                       gl.glPushMatrix();
                       gl.glTranslatef(rand,cont,0.0f);    
                       gl.glScalef(0.2f, 0.2f, 0.2f);
                           arbol.arbol(gl);
                       gl.glPopMatrix();
                       gl.glPushMatrix();
                       gl.glTranslatef(rand2,cont,0.0f);      
                       gl.glScalef(0.2f, 0.2f, 0.2f);    
                       arbol.arbol(gl);  
                       gl.glPopMatrix();
                      }else{      
                       rand = (float)(Math.random() * (3 - 0 + 1)) + 0;
                       rand2 = (float)(Math.random() * (3 - 0 + 1)) + 0;
                       rand3 = (float)(Math.random() * (3 - 0 + 1)) + 0;
                       rand4 = (float)(Math.random() * (3 - 0 + 1)) + 0;
                       cont = 3;
                       } 
             break;
             case 2:
                  cont -=0.05;
                    gl.glTranslatef(rightM,0.0f,0.0f);
                    gl.glRotatef(-35,1.0f,0.0f,0.0f);
                    obj.draw_stan(gl, keys ['A'], keys ['S'], keys ['D'],true,keys ['G'],keys ['Z'],keys ['X']);
                    gl.glPopMatrix();
                    if( cont>-1.5&&cont<0.9&&(rightM>rand-0.5&&rightM<rand+0.5||rightM>rand2&&rightM<rand2+.5)){
                    vidas--;
                    cont = -3;
                   }
                    if(vidas == 0){
                        JOptionPane.showMessageDialog(null, "Perdiste");
                       vidas = 3;
                       
                    }
                    if(band == 6){
                        JOptionPane.showMessageDialog(null, "Ganaste, Pasas nivel 3");
                        juego = 3;
                    }
                    if(cont > -3){
                       gl.glPushMatrix();
                       gl.glTranslatef(rand,cont,0.0f);    
                       gl.glScalef(0.2f, 0.2f, 0.2f);
                           arbol.arbol(gl);
                       gl.glPopMatrix();
                       gl.glPushMatrix();
                       gl.glTranslatef(rand2,cont,0.0f);      
                       gl.glScalef(0.2f, 0.2f, 0.2f);    
                       arbol.arbol(gl);  
                       gl.glPopMatrix();
                      }else{      
                       rand = (float)(Math.random() * (3 - 0 + 1)) + 0;
                       rand2 = (float)(Math.random() * (3 - 0 + 1)) + 0;
                       rand3 = (float)(Math.random() * (3 - 0 + 1)) + 0;
                       rand4 = (float)(Math.random() * (3 - 0 + 1)) + 0;
                       cont = 3;
                       band ++;
                       } 
             break;
             case 3:
                  cont -=0.05;
                    gl.glTranslatef(-2.8f,rightM,0.0f);
                    gl.glRotatef(-35,1.0f,0.0f,0.0f);
                    obj.draw_stan(gl, keys ['A'], keys ['S'], keys ['D'],true,keys ['G'],keys ['Z'],keys ['X']);
                    gl.glPopMatrix();
                    if( cont<-2.2&&cont>-2.8&&(rightM>randx-0.5&&rightM<randx+0.5||rightM>randx2&&rightM<randx2+.5)){
                        vidas--;
                        cont = -4;
  
                    }
                    if(vidas == 0){
                        JOptionPane.showMessageDialog(null, "Perdiste");
                        vidas = 3;
                    }   
                    if(band == 6){
                        JOptionPane.showMessageDialog(null, "Ganaste, Terminaste el juego");
                        juego = 3;
                    }
                    if(cont > -4){
                        gl.glPushMatrix();
                        gl.glTranslatef(cont,randx,0.0f);    
                        gl.glScalef(0.2f, 0.2f, 0.2f);
                        arbol.arbol(gl);
                        gl.glPopMatrix();
                        gl.glPushMatrix();
                        gl.glTranslatef(cont,randx2,0.0f);      
                        gl.glScalef(0.2f, 0.2f, 0.2f);    
                        arbol.arbol(gl);  
                        gl.glPopMatrix();
                        }else{      
                        randx = (int) ((Math.random() * (3 - (-1) + 1)) + (-1));
                        randx2 = (int) ((Math.random() * (3 - (-1) + 1)) + (-1));
                        rand3 = (float)(Math.random() * (3 - 0 + 1)) + 0;
                        rand4 = (float)(Math.random() * (3 - 0 + 1)) + 0;
                        cont = 3;
                        band ++;
                          }     
                    
        }
                break;
                      case 3:
                       gl.glPushMatrix();
         switch (juego){
             case 1: 
                    cont -=0.05;
                    gl.glTranslatef(rightM,0.0f,0.0f);
                    paimon.paimon(gl, keys ['Q'], keys ['W'],keys ['E'],keys ['A'],keys ['S'],keys ['D'],keys ['F']);
                    gl.glPopMatrix();
                    if( cont>-1.5&&cont<0.9&&(rightM>rand-0.5&&rightM<rand+0.5||rightM>rand2&&rightM<rand2+.5)){
                    recoger++;
                    cont = -3;
                   }
                    if(recoger == 3){
                        JOptionPane.showMessageDialog(null, "Ganaste pasas nivel 2");
                       recoger = 0;
                       juego =2;
                       
                    }
                    if(cont > -3){
                       gl.glPushMatrix();
                       gl.glTranslatef(rand,cont,0.0f);    
                       gl.glScalef(0.2f, 0.2f, 0.2f);
                           arbol.arbol(gl);
                       gl.glPopMatrix();
                       gl.glPushMatrix();
                       gl.glTranslatef(rand2,cont,0.0f);      
                       gl.glScalef(0.2f, 0.2f, 0.2f);    
                       arbol.arbol(gl);  
                       gl.glPopMatrix();
                      }else{      
                       rand = (float)(Math.random() * (3 - 0 + 1)) + 0;
                       rand2 = (float)(Math.random() * (3 - 0 + 1)) + 0;
                       rand3 = (float)(Math.random() * (3 - 0 + 1)) + 0;
                       rand4 = (float)(Math.random() * (3 - 0 + 1)) + 0;
                       cont = 3;
                       } 
             break;
             case 2:
                  cont -=0.05;
                    gl.glTranslatef(rightM,0.0f,0.0f);
                    paimon.paimon(gl, keys ['Q'], keys ['W'],keys ['E'],keys ['A'],keys ['S'],keys ['D'],keys ['F']);
                    gl.glPopMatrix();
                    if( cont>-1.5&&cont<0.9&&(rightM>rand-0.5&&rightM<rand+0.5||rightM>rand2&&rightM<rand2+.5)){
                    vidas--;
                    cont = -3;
                   }
                    
                    if(band == 6){
                        JOptionPane.showMessageDialog(null, "Ganaste");
                        juego = 3;
                    }
                    if(vidas == 0){
                        JOptionPane.showMessageDialog(null, "Perdiste");
                       vidas = 3;
                       
                    }
                    if(cont > -3){
                       gl.glPushMatrix();
                       gl.glTranslatef(rand,cont,0.0f);    
                       gl.glScalef(0.2f, 0.2f, 0.2f);
                           arbol.arbol(gl);
                       gl.glPopMatrix();
                       gl.glPushMatrix();
                       gl.glTranslatef(rand2,cont,0.0f);      
                       gl.glScalef(0.2f, 0.2f, 0.2f);    
                       arbol.arbol(gl);  
                       gl.glPopMatrix();
                      }else{      
                       rand = (float)(Math.random() * (3 - 0 + 1)) + 0;
                       rand2 = (float)(Math.random() * (3 - 0 + 1)) + 0;
                       rand3 = (float)(Math.random() * (3 - 0 + 1)) + 0;
                       rand4 = (float)(Math.random() * (3 - 0 + 1)) + 0;
                       cont = 3;
                       band ++;
                       } 
             break;
             case 3:
                  cont -=0.05;
                    gl.glTranslatef(-2.8f,rightM,0.0f);
                     paimon.paimon(gl, keys ['Q'], keys ['W'],keys ['E'],keys ['A'],keys ['S'],keys ['D'],keys ['F']);
                    gl.glPopMatrix();
                    if( cont<-2.2&&cont>-2.8&&(rightM>randx-0.5&&rightM<randx+0.5||rightM>randx2&&rightM<randx2+.5)){
                        vidas--;
                        cont = -4;
  
                    }
                    if(vidas == 0){
                        JOptionPane.showMessageDialog(null, "Perdiste");
                        vidas = 3;
                    }   
                    if(band == 6){
                        JOptionPane.showMessageDialog(null, "Ganaste, Terminaste el juego");
                        juego = 3;
                    }
                    if(cont > -4){
                        gl.glPushMatrix();
                        gl.glTranslatef(cont,randx,0.0f);    
                        gl.glScalef(0.2f, 0.2f, 0.2f);
                        arbol.arbol(gl);
                        gl.glPopMatrix();
                        gl.glPushMatrix();
                        gl.glTranslatef(cont,randx2,0.0f);      
                        gl.glScalef(0.2f, 0.2f, 0.2f);    
                        arbol.arbol(gl);  
                        gl.glPopMatrix();
                        }else{      
                        randx = (int) ((Math.random() * (3 - (-1) + 1)) + (-1));
                        randx2 = (int) ((Math.random() * (3 - (-1) + 1)) + (-1));
                        rand3 = (float)(Math.random() * (3 - 0 + 1)) + 0;
                        rand4 = (float)(Math.random() * (3 - 0 + 1)) + 0;
                        cont = 3;
                        band ++;
                          }     
                    
        }
                break;
                
                default:
                    gl.glPushMatrix();
                   
        //gl.glScaled(0.5f,0.5f,0.5f);
         gl.glTranslatef(0.0f,0.0f,0.0f);
       paimon.paimon(gl, keys ['Q'], keys ['W'],keys ['E'],keys ['A'],keys ['S'],keys ['D'],keys ['F']);
        gl.glPopMatrix();
         gl.glPushMatrix();
//        gl.glScaled(0.5f,0.5f,0.5f);
       gl.glTranslatef(2.5f,0.0f,0.0f);
        gl.glRotatef(-35,1.0f,0.0f,0.0f);
        obj.draw_stan(gl, keys ['A'], keys ['S'], keys ['D'],keys ['F'],keys ['G'],keys ['Z'],keys ['X']);
        gl.glPopMatrix();
        gl.glPushMatrix();
        gl.glTranslatef(-6.0f,0.0f,0.0f);
        gl.glRotatef(25,1.0f,0.0f,0.0f);
          jerry.draw_jerry(gl, keys ['A'], keys ['S'],keys ['D'],keys ['F'],keys ['G'],keys ['Z'],keys ['X']);
          gl.glPopMatrix();
      //  gl.glScaled(0.5f,0.5f,0.5f);
             
            //paimon
//              gl.glTranslatef(rightM,0.0f,0.0f);
//              paimon.paimon(gl, false, false, false, false, false, false, false);
         //togedemaru           
//         gl.glTranslatef(rightM,0.0f,0.0f);
//         gl.glRotatef(-35,1.0f,0.0f,0.0f);
//         gl.glScaled(0.5f,0.5f,0.5f);
//         obj.draw_stan(gl, false, false, false, false, false, false, false);
         //jerry
//         gl.glTranslatef(rightM,0.0f,0.0f);
//         jerry.draw_jerry(gl, keys ['A'], keys ['S'],keys ['D'],keys ['F'],keys ['G'],keys ['Z'],keys ['X']);
//         gl.glPopMatrix();
//         cont -=0.02;
//         if( cont>-1.5&&cont<0.9&&(rightM>rand-0.5&&rightM<rand+0.5||rightM>rand2&&rightM<rand2+.5)){
//             //vidas--;
//             recoger++;
//             cont = -3;
//         }
//     
//         // if(vidas == 0){
//              if(recoger == 3){
////              JOptionPane.showMessageDialog(null, "Perdiste");
////              vidas = 3;
//                 JOptionPane.showMessageDialog(null, "Ganaste"); 
//                 recoger = 0;
//              }   
//         
//         
//         if(cont > -3){
//             
//         gl.glPushMatrix();
//         gl.glTranslatef(rand,cont,0.0f);    
//         gl.glScalef(0.2f, 0.2f, 0.2f);
//             arbol.arbol(gl);
//         gl.glPopMatrix();
//         gl.glPushMatrix();
//         gl.glTranslatef(rand2,cont,0.0f);      
//         gl.glScalef(0.2f, 0.2f, 0.2f);    
//         arbol.arbol(gl);  
//         gl.glPopMatrix();
//         
//         
//         
//        }else{      
//         
//         rand = (float)(Math.random() * (3 - 0 + 1)) + 0;
//         rand2 = (float)(Math.random() * (3 - 0 + 1)) + 0;
//         rand3 = (float)(Math.random() * (3 - 0 + 1)) + 0;
//         rand4 = (float)(Math.random() * (3 - 0 + 1)) + 0;
//         cont = 3;
//         
//         }  
              
        
        }
        
        
       
        
        gl.glFlush();
    }
    public void dispose(GLAutoDrawable drawable) {
        // Liberar los recursos utilizados por el renderizador de texto
        textRenderer.dispose();
    }
    
    public void displayChanged(GLAutoDrawable drawable, boolean modeChanged, boolean deviceChanged){
        {}}
    public int flag2(int flag){
    int flag2=flag;
    
    return flag2;}
        
        
    
   public void mouseClicked(MouseEvent e){}
    public void mouseEntered(MouseEvent e){}
    public void mouseExited(MouseEvent e){}
    public void mouseReleased(MouseEvent e){}
    public void mouseMoved(MouseEvent e){}
    public void keyTyped(KeyEvent e){}   
    public void keyReleased(KeyEvent e){}
    public void mouseWheelMoved(MouseWheelEvent e) {
        int gira = e.getWheelRotation();
        if(gira<0){
        zoom -= 0.1;
        }
        else{
            zoom +=0.1;
        }
    }
    
    public void mousePressed(MouseEvent e){
        oldMouseX = e.getX();
        oldMouseY = e.getY();     
    }
    
    public void mouseDragged(MouseEvent e){
        
        int x = e.getX();
        int y = e.getY();
        Dimension size = e.getComponent().getSize();
        float thetaX = 360.0f * ( (float)(x-oldMouseX)/(float)size.width);
        float thetaY = 360.0f * ( (float)(oldMouseY-y)/(float)size.height);
        oldMouseX = x;
        oldMouseY = y;
        view_rotx += thetaX;
        view_roty += thetaY;
   
    }
    
    
    
    public void keyPressed(KeyEvent e){
        if (e.getKeyCode()<250 && keys[e.getKeyCode()]==false){
            keys['A']=false;
            keys['S']=false;
            keys['D']=false;
            keys['F']=false;
            keys['G']=false;
            keys['X']=false;
            keys['Z']=false;
            keys['1']=false;
            keys['2']=false;
            keys['3']=false;
            keys['W']=false;
            keys['E']=false;
            
            
            keys[e.getKeyCode()]=true; 
            
            switch(e.getKeyCode()){
                case 'A':
                   
                    reproducir(son5);
                    break;
                case 'S':
                    reproducir(son2);
                    break;
                case 'D':
                    reproducir(son3);
                    break;
                    case 'G':
                    reproducir(son4);
                    break;
                        case 'F':
                    reproducir(son1);
                    break;
                    
                     case 'Z':
                    reproducir(son6);
                    break;
                    case 'X':
                    reproducir(son7);
                    break;
                    case '1':
                            Flag2=1;
                    reproducir(son7);
                    break;
                    case '2':
                                Flag2=2;
                    reproducir(son7);
                    break;
                    case '3':
                                    Flag2=3;
                    reproducir(son7);
                    break;
                   case 'E':
                     rightM += 0.4;
                     break;
                    case 'W':
                      rightM -= 0.4;
                     break;
                    
                       
            }
        }
        else
            keys[e.getKeyCode()]=false;    
    }
    public void reproducir(String efecto){
        
        try{
            clip = AudioSystem.getClip();
            clip.open(AudioSystem.getAudioInputStream(new File (efecto)));
            clip.start();
        }catch(Exception e){
            System.out.println("Error de carga de sonido");
        }
    }
    public static synchronized void sonidoFondo(){
        new Thread(new Runnable(){
            public void run(){
                File s = new File(son1);
                try{
                    clipFondo = AudioSystem.getClip();
                    AudioInputStream inputstream = AudioSystem.getAudioInputStream(s);
                    clipFondo.open(inputstream);
                    clipFondo.start();
                }catch(Exception e){
                    System.err.println(e.getMessage());
                }
            }
        }).start();
    }
 
    
    public static void jOriginalMouseClicked(MouseEvent evt){
       Flag=1;
       
        System.out.println("1");
    };
    
 public static void jOriginal2MouseClicked(MouseEvent evt){
       Flag=2;
       System.out.println("2");
        
    };
 public static void jOriginal3MouseClicked(MouseEvent evt){
       Flag=3;
        
    };
 public static void jOriginal4MouseClicked(MouseEvent evt){
       Flag=4;
        System.out.println("4");
    };
  public static void jOriginal5MouseClicked(MouseEvent evt){
       Flag=5;
        
    };
  
  public static void jOriginal6MouseClicked(MouseEvent evt){
       Flag=6;
        
    };
  
  public static void jOriginal7MouseClicked(MouseEvent evt){
       Flag=7;
        
    };
  public static void jInstruccionesMouseClicked(MouseEvent evt){
       JOptionPane.showMessageDialog(null, "Instrucciones \n"
                + "Juego 1: recolectar 3 objetos para pasar de nivel \n"
                + "Juego 2: Esquivar los objetos que vienen verticalmente \n"
                + "Juego 3: Esquivar los objetos que vienen horixontalmente \n"
                + "W: mover izquierda\n" 
                + "E: mover derecha\n"
                + "Escoger personaje\n"
                + "1. Jerry\n"
                + "2. Togedemaru\n"
                + "3. Paimon\n");
        
    };
    public static void jAcercaMouseClicked(MouseEvent evt){
        JOptionPane.showMessageDialog(null, "Juego \n"
                + "Autores: Perez Pichardo Antonio Uriel \n"
                + "No. Control: 20280746\n"
                + "Mejia Maya Bruno \n"
                + "No. Control: 20280793\n" 
                + "De La Cruz Balbuena Saul Jesus\n"
                + "No. Control: 20280736\n" );
    }
    
}

