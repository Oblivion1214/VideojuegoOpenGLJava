package org.yourorghere;

import javax.media.opengl.GL;
import javax.media.opengl.glu.GLU;
import javax.media.opengl.glu.GLUquadric;
/**
 *
 * @author saulj
 */

public class Arbol {
    
    //precision and global variables
    private static final int SLICES=40;
    private static final int STACKS=40;
    private GLUquadric q=null;
    private static int mvt=0;
    
    //heigth and widht of each components
    private static final float WIDTH_COPA=0.8f;
    private static final float TOP_BASE=0.30f;
    private static final float BOTTOM_BASE=0.5f;
    private static final float HEIGHT_BASE=3.0f;
    
    //position of each component int the window
    public Arbol(){}
    
    public void arbol (GL gl){
        
        GLU glu = new GLU();
        q=glu.gluNewQuadric();
        glu.gluQuadricDrawStyle(q, GLU.GLU_FILL);
        glu.gluQuadricOrientation(q, GLU.GLU_OUTSIDE);
        glu.gluQuadricNormals(q, GLU.GLU_SMOOTH);
        
        
        
        mvt++;
        draw_top(gl, glu);
        draw_base(gl, glu);
        set_white_material(gl);
    }
    
    public void draw_base (GL gl, GLU glu){
        //Base
        gl.glPushMatrix();    
        set_brown_material(gl);
        gl.glRotatef(90f, 1f, 0f, 0f);
        glu.gluCylinder(q, TOP_BASE, BOTTOM_BASE, HEIGHT_BASE, SLICES, STACKS);
        gl.glRotatef(90f, -1f, 0f, 0f);
        gl.glTranslatef(0.0f, -HEIGHT_BASE, 0f);
        gl.glRotatef(90f, 1f, 0f, 0f);
        glu.gluDisk(q, 0f, BOTTOM_BASE, SLICES, STACKS);
        gl.glPopMatrix();
        
    }
        
    public void draw_top (GL gl, GLU glu){
            
        //we create head   
            gl.glPushMatrix();
            set_green_material(gl);
            gl.glTranslatef(0.0f, TOP_BASE, 0f);
            glu.gluSphere(q, WIDTH_COPA, SLICES, STACKS);
            gl.glPopMatrix();
             
    }
    
    public void set_green_material (GL gl){
        
        float mat_ambient[]={0.0f,0.70f,0.28f,1.0f};
        float mat_diffuse[]={1.0f,1.0f,1.0f,1.0f};
        float mat_specular[]={0.8f,0.8f,0.8f,1.0f};
        float shine=35f;    
                
        gl.glMaterialfv(GL.GL_FRONT_AND_BACK,GL.GL_AMBIENT,mat_ambient, 0);
        gl.glMaterialfv(GL.GL_FRONT_AND_BACK,GL.GL_DIFFUSE,mat_diffuse,0);
        gl.glMaterialfv(GL.GL_FRONT_AND_BACK,GL.GL_SPECULAR,mat_specular,0);
        gl.glMaterialf(GL.GL_FRONT_AND_BACK,GL.GL_SHININESS,shine);
        
    }
    
    public void set_brown_material (GL gl){
        
        float mat_ambient[]={0.43f,0.31f,0.16f,0.47f};
        float mat_diffuse[]={0.2f,0.2f,0.2f,1.0f};
        float mat_specular[]={1.0f,1.0f,1.0f,1.0f};
        float shine=30.0f;    
                
        gl.glMaterialfv(GL.GL_FRONT_AND_BACK,GL.GL_AMBIENT,mat_ambient, 0);
        gl.glMaterialfv(GL.GL_FRONT_AND_BACK,GL.GL_DIFFUSE,mat_diffuse,0);
        gl.glMaterialfv(GL.GL_FRONT_AND_BACK,GL.GL_SPECULAR,mat_specular,0);
        gl.glMaterialf(GL.GL_FRONT_AND_BACK,GL.GL_SHININESS,shine);
        
    }   
    
    public void set_white_material (GL gl){
        
        float mat_ambient[]={0.86f,0.86f,0.86f,0.84f};
        float mat_diffuse[]={0.2f,0.2f,0.2f,1.0f};
        float mat_specular[]={1.0f,1.0f,1.0f,1.0f};
        float shine=0.0f;    
                
        gl.glMaterialfv(GL.GL_FRONT_AND_BACK,GL.GL_AMBIENT,mat_ambient, 0);
        gl.glMaterialfv(GL.GL_FRONT_AND_BACK,GL.GL_DIFFUSE,mat_diffuse,0);
        gl.glMaterialfv(GL.GL_FRONT_AND_BACK,GL.GL_SPECULAR,mat_specular,0);
        gl.glMaterialf(GL.GL_FRONT_AND_BACK,GL.GL_SHININESS,shine);
        
    }   
    
}
