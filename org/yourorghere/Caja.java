
package org.yourorghere;

import com.sun.opengl.util.texture.Texture;
import javax.media.opengl.GL;
import javax.media.opengl.glu.GLU;
import javax.media.opengl.glu.GLUquadric;

public class Caja {
    
    
    //precision and global variables
    private static final int SLICES=40; //subdiviciones de la figura
    private static final int STACKS=40;
    private GLUquadric q=null;// siempre en nulo
    private static int mvt=0;//generar mov es una bandera
    float i =0;
    //heigth and widht of each components

    public Caja() {
    }
    
    public void Caja(GL gl){
    
             
        GLU glu = new GLU();
        q=glu.gluNewQuadric();
        glu.gluQuadricDrawStyle(q, GLU.GLU_FILL);
        glu.gluQuadricOrientation(q, GLU.GLU_OUTSIDE);
        glu.gluQuadricNormals(q, GLU.GLU_SMOOTH);
        draw_box(gl, glu);
    }
    
     public void draw_box (GL gl, GLU glu){
         gl.glPushMatrix();
       // set_transparent_material(gl, 0.005f);
        set_Yellow_material(gl);
        box(gl);
        gl.glPopMatrix();
    
    }   
     public void draw_box1 (GL gl, GLU glu){
         gl.glPushMatrix();
        set_transparent_material(gl, 0.005f);
         //set_Yellow_material(gl);
        box(gl);
        gl.glPopMatrix();
    
    }   
    
    
    
        public void box (GL gl){
        gl.glBegin(GL.GL_POLYGON);/* f1: front */
            gl.glNormal3f(-0.5f,0.0f,0.0f);
            gl.glVertex3f(0.0f,0.0f,0.0f);
            gl.glVertex3f(0.0f,0.0f,0.5f);
            gl.glVertex3f(0.5f,0.0f,0.5f);
            gl.glVertex3f(0.5f,0.0f,0.0f);
          gl.glEnd();
          gl.glBegin(GL.GL_POLYGON);/* f2: bottom */
            gl.glNormal3f(0.0f,0.0f,-0.5f);
            gl.glVertex3f(0.0f,0.0f,0.0f);
            gl.glVertex3f(0.5f,0.0f,0.0f);
            gl.glVertex3f(0.5f,0.5f,0.0f);
            gl.glVertex3f(0.0f,0.5f,0.0f);
          gl.glEnd();
          gl.glBegin(GL.GL_POLYGON);/* f3:back */
            gl.glNormal3f(0.5f,0.0f,0.0f);
            gl.glVertex3f(0.5f,0.5f,0.0f);
            gl.glVertex3f(0.5f,0.5f,0.5f);
            gl.glVertex3f(0.0f,0.5f,0.5f);
            gl.glVertex3f(0.0f,0.5f,0.0f);
          gl.glEnd();
          gl.glBegin(GL.GL_POLYGON);/* f4: top */
            gl.glNormal3f(0.0f,0.0f,0.5f);
            gl.glVertex3f(0.5f,0.5f,0.5f);
            gl.glVertex3f(0.5f,0.0f,0.5f);
            gl.glVertex3f(0.0f,0.0f,0.5f);
            gl.glVertex3f(0.0f,0.5f,0.5f);
          gl.glEnd();
          gl.glBegin(GL.GL_POLYGON);/* f5: left */
            gl.glNormal3f(0.0f,0.5f,0.0f);
            gl.glVertex3f(0.0f,0.0f,0.0f);
            gl.glVertex3f(0.0f,0.5f,0.0f);
            gl.glVertex3f(0.0f,0.5f,0.5f);
            gl.glVertex3f(0.0f,0.0f,0.5f);
          gl.glEnd();
          gl.glBegin(GL.GL_POLYGON);/* f6: right */
            gl.glNormal3f(0.0f,-0.5f,0.0f);
            gl.glVertex3f(0.5f,0.0f,0.0f);
            gl.glVertex3f(0.5f,0.0f,0.5f);
            gl.glVertex3f(0.5f,0.5f,0.5f);
            gl.glVertex3f(0.5f,0.5f,0.0f);
          gl.glEnd();
}
    
     public void draw_torus (GL gl, float R, float r, int N, int n){
        
        int maxn= 1000;
        n=Math.min(n,maxn-1);
        N=Math.min(N,maxn-1);
        float rr=1.5f*r;
        double dv=2*Math.PI/n;
        double dw=2*Math.PI/N;
        double v=0.0f;
        double w=0.0f;
        while(w<2*Math.PI+dw)
        {
            v=0.0f;
            gl.glBegin(GL.GL_TRIANGLE_STRIP);
            while(v<2*Math.PI+dv)
            {
                gl.glNormal3d(
                        (R+rr*Math.cos(v))*Math.cos(w)-(R+r*Math.cos(v))*Math.cos(w),
                        (R+rr*Math.cos(v))*Math.sin(w)-(R+r*Math.cos(v))*Math.sin(w),
                        (rr*Math.sin(v)-r*Math.sin(v)));
                gl.glVertex3d((R+r*Math.cos(v))*Math.cos(w),
                           (R+r*Math.cos(v))*Math.sin(w),
                            r*Math.sin(v));
                gl.glNormal3d(
                        (R+rr*Math.cos(v+dv))*Math.cos(w+dw)-(R+r*Math.cos(v+dv))*Math.cos(w+dw),
                        (R+rr*Math.cos(v+dv))*Math.sin(w+dw)-(R+r*Math.cos(v+dv))*Math.sin(w+dw),
                        rr*Math.sin(v+dv)-r*Math.sin(v+dv));
                gl.glVertex3d((R+r*Math.cos(v+dv))*Math.cos(w+dw),
                           (R+r*Math.cos(v+dv))*Math.sin(w+dw),
                            r*Math.sin(v+dv));
                v+=dv;
            }
            gl.glEnd();
            w+=dw;
        }
    }
     
      public void fondo(GL gl,GLU glu,Texture t){
        
        int m = t.getTextureObject();
        gl.glEnable(GL.GL_TEXTURE_2D);
        
        gl.glBindTexture(GL.GL_TEXTURE_2D, m);
        gl.glBegin(GL.GL_QUADS);
        
        gl.glTexCoord2d(0.0f, 1.0f);
        gl.glVertex3d(-6.0f, -6.0f, -6.0f);
        
        gl.glTexCoord2d(1.0f, 1.0f);
        gl.glVertex3d(6.0f, -6.0f, -6.0f);
        
        gl.glTexCoord2d(1.0f, 0.0f);
        gl.glVertex3d(6.0f, 6.0f, -6.0f);
        
        gl.glTexCoord2d(0.0f, 0.0f);
        gl.glVertex3d(-6.0f, 6.0f, -6.0f);
        
        gl.glTexCoord2d(0.0f, 0.0f);
        gl.glVertex3d(-6.0f, 6.0f, -6.0f);
        
        gl.glEnd();
        
        
        gl.glDisable(GL.GL_TEXTURE_2D);
        
        gl.glFlush();
        
    }
    public void set_transparent_material(GL gl, float alpha) {
    float mat_ambient[] = { 0.0f, 0.0f, 0.0f, alpha };
    float mat_diffuse[] = { 0.0f, 0.0f, 0.0f, alpha };
    float mat_specular[] = { 0.0f, 0.0f, 0.0f, alpha };
    float shine = 0.0f;

    gl.glEnable(GL.GL_BLEND);
    gl.glBlendFunc(GL.GL_SRC_ALPHA, GL.GL_ONE_MINUS_SRC_ALPHA);

    gl.glMaterialfv(GL.GL_FRONT_AND_BACK, GL.GL_AMBIENT, mat_ambient, 0);
    gl.glMaterialfv(GL.GL_FRONT_AND_BACK, GL.GL_DIFFUSE, mat_diffuse, 0);
    gl.glMaterialfv(GL.GL_FRONT_AND_BACK, GL.GL_SPECULAR, mat_specular, 0);
    gl.glMaterialf(GL.GL_FRONT_AND_BACK, GL.GL_SHININESS, shine);
}
    public void set_body_material (GL gl){
        
        float mat_ambient[]={0.65f,0.65f,0.65f,1f};
        float mat_diffuse[]={.5f, .5f,.5f,0f};
        float mat_specular[]={0f,0f,0f,.8f};
        float shine=15f;    
               
        gl.glMaterialfv(GL.GL_FRONT_AND_BACK,GL.GL_AMBIENT,mat_ambient, 0);
        gl.glMaterialfv(GL.GL_FRONT_AND_BACK,GL.GL_DIFFUSE,mat_diffuse,0);
        gl.glMaterialfv(GL.GL_FRONT_AND_BACK,GL.GL_SPECULAR,mat_specular,0);
        gl.glMaterialf(GL.GL_FRONT_AND_BACK,GL.GL_SHININESS,shine);
        
    }
  
   public void set_white_material (GL gl){
        
        float mat_ambient[]={1.0f,1.0f,1.0f,.33f};
        float mat_diffuse[]={0.79f,0.79f,0.79f,.6f};
        float mat_specular[]={.0f,.0f,.0f,.0f};
        float shine=5f;    
               
        gl.glMaterialfv(GL.GL_FRONT_AND_BACK,GL.GL_AMBIENT,mat_ambient, 0);
        gl.glMaterialfv(GL.GL_FRONT_AND_BACK,GL.GL_DIFFUSE,mat_diffuse,0);
        gl.glMaterialfv(GL.GL_FRONT_AND_BACK,GL.GL_SPECULAR,mat_specular,0);
        gl.glMaterialf(GL.GL_FRONT_AND_BACK,GL.GL_SHININESS,shine);
        
        
        
    }
   public void set_Yellow_material (GL gl){
        
        float mat_ambient[]={.98f,.98f,0f,.33f};
        float mat_diffuse[]={0.79f,0.79f,0.79f,.6f};
        float mat_specular[]={.0f,.0f,.0f,.0f};
        float shine=5f;    
               
        gl.glMaterialfv(GL.GL_FRONT_AND_BACK,GL.GL_AMBIENT,mat_ambient, 0);
        gl.glMaterialfv(GL.GL_FRONT_AND_BACK,GL.GL_DIFFUSE,mat_diffuse,0);
        gl.glMaterialfv(GL.GL_FRONT_AND_BACK,GL.GL_SPECULAR,mat_specular,0);
        gl.glMaterialf(GL.GL_FRONT_AND_BACK,GL.GL_SHININESS,shine);
        
    }
   
   
    public void set_red_material (GL gl){
        
        float mat_ambient[]={1f,.45f,0f,.33f};
        float mat_diffuse[]={0.79f,0.79f,0.79f,.6f};
        float mat_specular[]={.0f,.0f,.0f,.0f};
        float shine=5f;    
               
        gl.glMaterialfv(GL.GL_FRONT_AND_BACK,GL.GL_AMBIENT,mat_ambient, 0);
        gl.glMaterialfv(GL.GL_FRONT_AND_BACK,GL.GL_DIFFUSE,mat_diffuse,0);
        gl.glMaterialfv(GL.GL_FRONT_AND_BACK,GL.GL_SPECULAR,mat_specular,0);
        gl.glMaterialf(GL.GL_FRONT_AND_BACK,GL.GL_SHININESS,shine);
        
    }
   public void set_black_material (GL gl){
        
        float mat_ambient[]={0f,0f,0f,.33f};
        float mat_diffuse[]={0.79f,0.79f,0.79f,.6f};
        float mat_specular[]={.0f,.0f,.0f,.0f};
        float shine=5f;    
               
        gl.glMaterialfv(GL.GL_FRONT_AND_BACK,GL.GL_AMBIENT,mat_ambient, 0);
        gl.glMaterialfv(GL.GL_FRONT_AND_BACK,GL.GL_DIFFUSE,mat_diffuse,0);
        gl.glMaterialfv(GL.GL_FRONT_AND_BACK,GL.GL_SPECULAR,mat_specular,0);
        gl.glMaterialf(GL.GL_FRONT_AND_BACK,GL.GL_SHININESS,shine);
        
    }
    
    }
    
    

