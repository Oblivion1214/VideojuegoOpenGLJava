package org.yourorghere;

import javax.media.opengl.GL;
import javax.media.opengl.glu.GLU;
import javax.media.opengl.glu.GLUquadric;
/**
 *
 * @author saulj
 */

public class Pescado {
    
    //precision and global variables
    private static final int SLICES=40;
    private static final int STACKS=40;
    private GLUquadric q=null;
    private static int mvt=0;
    
    //heigth and widht of each components
    private static final float WIDTH_HEAD=0.08f;
    private static final float WIDTH_EYES=0.02f;
    private static final float Tail =0.05f;
    private static final float Thorn =0.02f;
    
    
    //position of each component int the window
    public Pescado(){}
    
    public void pescado (GL gl){
        
        GLU glu = new GLU();
        q=glu.gluNewQuadric();
        glu.gluQuadricDrawStyle(q, GLU.GLU_FILL);
        glu.gluQuadricOrientation(q, GLU.GLU_OUTSIDE);
        glu.gluQuadricNormals(q, GLU.GLU_SMOOTH);
        
        
        
        mvt++;
        draw_head(gl, glu);
        draw_body(gl, glu);
        draw_tail(gl, glu);
        set_white_material(gl);
    }
    
    
    public void draw_body (GL gl, GLU glu){
        //Thorn 1  
        gl.glPushMatrix();
        set_white_material(gl);
        gl.glTranslatef(1.2f, 0f, 0.2f);
        gl.glScalef(Thorn , Thorn+0.1f, 0.02f);
        box(gl);
        gl.glPopMatrix();
        
        //Thorn 2
        gl.glPushMatrix();
        set_white_material(gl);
        gl.glTranslatef(1.1f, 0f, 0.2f);
        gl.glScalef(Thorn , Thorn+0.1f, 0.02f);
        box(gl);
        gl.glPopMatrix();
        
        //Thorn 3
        gl.glPushMatrix();
        set_white_material(gl);
        gl.glTranslatef(1f, 0f, 0.2f);
        gl.glScalef(Thorn , Thorn+0.1f, 0.02f);
        box(gl);
        gl.glPopMatrix();
        
        //Thorn 4
        gl.glPushMatrix();
        set_white_material(gl);
        gl.glTranslatef(1.3f, 0.05f, 0.2f);
        gl.glRotatef(90f, 0f, 0f, 1f);
        gl.glScalef(Thorn , Thorn+0.35f, 0.02f);
        box(gl);
        gl.glPopMatrix();
    }
     
    
    public void draw_head (GL gl, GLU glu){
            
            //we create head   
            gl.glPushMatrix();
            set_turquesa_material(gl);
            gl.glTranslatef(1.3f, 0.05f, 0.2f);
            glu.gluSphere(q, WIDTH_HEAD, SLICES, STACKS);
            gl.glPopMatrix();
            
            //we create eye 1
            gl.glPushMatrix();
            set_black_material(gl);
            gl.glTranslatef(1.34f, 0.09f, 0.15f);     
            glu.gluSphere(q, WIDTH_EYES, SLICES, STACKS);
            gl.glPopMatrix();
            
            //we create eye 2
            gl.glPushMatrix();
            set_black_material(gl);
            gl.glTranslatef(1.34f, 0.09f, 0.25f);  
            glu.gluSphere(q, WIDTH_EYES, SLICES, STACKS);
            gl.glPopMatrix();
            
            //mouth
            gl.glPushMatrix();
            set_black_material(gl);
            gl.glTranslatef(1.358f, 0.03f, 0.175f);
            gl.glRotatef(90f, 1f, 0f, 0f);
            gl.glScalef(Thorn, Thorn+0.04f, 0.02f);
            box(gl);
            gl.glPopMatrix();
             
    }
    
    public void draw_tail (GL gl, GLU glu){
        
        //Tail 1  
        gl.glPushMatrix();
        set_turquesa_material(gl);
        gl.glTranslatef(0.93f, 0.05f, 0.2f);
        gl.glRotatef(45, 0f, 0f, 1.0f);
        gl.glScalef(Thorn , Thorn+0.1f, 0.02f);
        box(gl);
        gl.glPopMatrix();
        
        //Tail 2
        gl.glPushMatrix();
        set_turquesa_material(gl);
        gl.glTranslatef(0.84f, -0.02f, 0.2f);
        gl.glRotatef(-45, 0f, 0f, 1.0f);
        gl.glScalef(Thorn , Thorn+0.1f, 0.02f);
        box(gl);
        gl.glPopMatrix();
        
    }

    public void set_blue_marine_material (GL gl){
        
        float[] mat_ambient ={ 0.25f,0.34f,0.52f,1.0f};
        float[] mat_diffuse ={ 0.1f,0.1f,0.1f,1.0f};
        float[] mat_specular ={ 0.25f,0.34f,0.52f,1.0f};
        float shine =5.0f ;
        
        gl.glMaterialfv(GL.GL_FRONT_AND_BACK,GL.GL_AMBIENT,mat_ambient, 0);
        gl.glMaterialfv(GL.GL_FRONT_AND_BACK,GL.GL_DIFFUSE,mat_diffuse,0);
        gl.glMaterialfv(GL.GL_FRONT_AND_BACK,GL.GL_SPECULAR,mat_specular,0);
        gl.glMaterialf(GL.GL_FRONT_AND_BACK,GL.GL_SHININESS,shine);
        
    }
    
    public void set_turquesa_material (GL gl){
        
        float[] mat_ambient ={ 0.36f,0.75f,0.72f,1.0f};
        float[] mat_diffuse ={ 0.1f,0.1f,0.1f,1.0f};
        float[] mat_specular ={ 0.25f,0.34f,0.52f,1.0f};
        float shine =5.0f ;
        
        gl.glMaterialfv(GL.GL_FRONT_AND_BACK,GL.GL_AMBIENT,mat_ambient, 0);
        gl.glMaterialfv(GL.GL_FRONT_AND_BACK,GL.GL_DIFFUSE,mat_diffuse,0);
        gl.glMaterialfv(GL.GL_FRONT_AND_BACK,GL.GL_SPECULAR,mat_specular,0);
        gl.glMaterialf(GL.GL_FRONT_AND_BACK,GL.GL_SHININESS,shine);
        
    }
    
    
    public void set_blue_material (GL gl){
        
        float mat_ambient[]={0.2f,0.2f,0.6f,1.0f};
        float mat_diffuse[]={1.0f,1.0f,1.0f,1.0f};
        float mat_specular[]={0.8f,0.8f,0.8f,1.0f};
        float shine=125.2f;    
                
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
    
    public void set_black_material (GL gl){
        
        float mat_ambient[]={0.0f,0.0f,0.0f,1.0f};
        float mat_diffuse[]={0.0f,0.0f,0.0f,1.0f};
        float mat_specular[]={0.0f,0.0f,0.0f,1.0f};
        float shine = 0.0f;
                 
        gl.glMaterialfv(GL.GL_FRONT_AND_BACK,GL.GL_AMBIENT,mat_ambient, 0);
        gl.glMaterialfv(GL.GL_FRONT_AND_BACK,GL.GL_DIFFUSE,mat_diffuse,0);
        gl.glMaterialfv(GL.GL_FRONT_AND_BACK,GL.GL_SPECULAR,mat_specular,0);
        gl.glMaterialf(GL.GL_FRONT_AND_BACK,GL.GL_SHININESS,shine);
        
    }
        
    public void box (GL gl){
        
        gl.glBegin(GL.GL_POLYGON);/* f1: front */
        gl.glColor3f(0.0f, 0.06f, 0.1f);
            gl.glNormal3f(-1.0f,0.0f,0.0f);
            gl.glVertex3f(0.0f,0.0f,0.0f);
            gl.glVertex3f(0.0f,0.0f,1.0f);
            gl.glVertex3f(1.0f,0.0f,1.0f);
            gl.glVertex3f(1.0f,0.0f,0.0f);
          gl.glEnd();
          gl.glBegin(GL.GL_POLYGON);/* f2: bottom */
          gl.glColor3f(0.0f, 0.06f, 0.1f);
            gl.glNormal3f(0.0f,0.0f,-1.0f);
            gl.glVertex3f(0.0f,0.0f,0.0f);
            gl.glVertex3f(1.0f,0.0f,0.0f);
            gl.glVertex3f(1.0f,1.0f,0.0f);
            gl.glVertex3f(0.0f,1.0f,0.0f);
          gl.glEnd();
          gl.glBegin(GL.GL_POLYGON);/* f3:back */
          gl.glColor3f(0.0f, 0.06f, 0.1f);
            gl.glNormal3f(1.0f,0.0f,0.0f);
            gl.glVertex3f(1.0f,1.0f,0.0f);
            gl.glVertex3f(1.0f,1.0f,1.0f);
            gl.glVertex3f(0.0f,1.0f,1.0f);
            gl.glVertex3f(0.0f,1.0f,0.0f);
          gl.glEnd();
          gl.glBegin(GL.GL_POLYGON);/* f4: top */
          gl.glColor3f(0.0f, 0.06f, 0.1f);
            gl.glNormal3f(0.0f,0.0f,1.0f);
            gl.glVertex3f(1.0f,1.0f,1.0f);
            gl.glVertex3f(1.0f,0.0f,1.0f);
            gl.glVertex3f(0.0f,0.0f,1.0f);
            gl.glVertex3f(0.0f,1.0f,1.0f);
          gl.glEnd();
          gl.glBegin(GL.GL_POLYGON);/* f5: left */
          gl.glColor3f(0.0f, 0.06f, 0.1f);
            gl.glNormal3f(0.0f,1.0f,0.0f);
            gl.glVertex3f(0.0f,0.0f,0.0f);
            gl.glVertex3f(0.0f,1.0f,0.0f);
            gl.glVertex3f(0.0f,1.0f,1.0f);
            gl.glVertex3f(0.0f,0.0f,1.0f);
          gl.glEnd();
          gl.glBegin(GL.GL_POLYGON);/* f6: right */
          gl.glColor3f(0.0f, 0.06f, 0.1f);
            gl.glNormal3f(0.0f,-1.0f,0.0f);
            gl.glVertex3f(1.0f,0.0f,0.0f);
            gl.glVertex3f(1.0f,0.0f,1.0f);
            gl.glVertex3f(1.0f,1.0f,1.0f);
            gl.glVertex3f(1.0f,1.0f,0.0f);
          gl.glEnd();
          
    }
    
    
}
