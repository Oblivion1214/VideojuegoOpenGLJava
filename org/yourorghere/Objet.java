
package org.yourorghere;

import com.sun.opengl.util.texture.Texture;
import javax.media.opengl.GL;
import javax.media.opengl.glu.GLU;
import javax.media.opengl.glu.GLUquadric;


public class Objet {
    //precision and global variables
    private static final int SLICES=40; //subdiviciones de la figura
    private static final int STACKS=40;
    private GLUquadric q=null;// siempre en nulo
    private static int mvt=0;//generar mov es una bandera
    float i =0;
    //heigth and widht of each components
   
     
    
    public Objet(){}
     
     public void draw_stan (GL gl, boolean a, boolean s, boolean d, boolean f, boolean g, boolean z, boolean x){
        
        GLU glu = new GLU();
        q=glu.gluNewQuadric();
        glu.gluQuadricDrawStyle(q, GLU.GLU_FILL);
        glu.gluQuadricOrientation(q, GLU.GLU_OUTSIDE);
        glu.gluQuadricNormals(q, GLU.GLU_SMOOTH);
        
        
         if (x) {
            
            i+=.5;
             gl.glTranslatef(i, 0, 0f); 
         }else  i=(float) 0.5;

        
        // draw_box(gl, glu);
      draw_body (gl, glu);
        
        
         
         
          if (a){
         
         }else{
          draw_mouth(gl, glu);
          }
           
         if (s){
          draw_feets3(gl, glu);
           angry(gl, glu);  
         }else{
          if (a){
          draw_feets2(gl, glu);
          draw_mouth2(gl, glu); 
         }else{
           draw_feets(gl, glu);
          }
         
          }
         
        
         
           if (f){
         draw_arms3(gl, glu);
         }else{
           if (g){
         draw_arms2(gl, glu);
         }else{
          draw_arms(gl, glu);
          cachetes(gl, glu, g);
          }
          }
         
         
           if(z){
               draw_orejas(gl, glu, g, x);
               angust(gl, glu);
         }
        
         
         
         
          if (x){
              draw_body3(gl, glu, g, x);
          draw_tail2(gl, glu);
         }else{
              draw_body2(gl, glu, g, x);
          
          
          if (d){
              
          draw_tail3(gl, glu);
         }else{
             draw_tail(gl, glu);
          
          }
          }
         
        
         
            
    }
     
     
     
      public void draw_body (GL gl, GLU glu){
          
         gl.glPushMatrix();
         set_body_material(gl);
        gl.glTranslatef(0.0f, 0.5f, 0f);
        glu.gluSphere(q, 1, SLICES, STACKS);
        gl.glPopMatrix(); 
    }
     
      public void angry (GL gl, GLU glu){
        gl.glPushMatrix();
      set_black_material(gl);
     
         gl.glTranslatef(0.1f, -.00099f, .9f);   
         gl.glRotatef(110, 0, 1, 0);
          
       glu.gluCylinder(q, .06, .06, .35, SLICES, STACKS);
       
        gl.glPopMatrix();
        
        gl.glPushMatrix();
      set_black_material(gl);
     
         gl.glTranslatef(-0.1f, -.00099f, .9f);   
         gl.glRotatef(-110, 0, 1, 0);
          
       glu.gluCylinder(q, .06, .06, .35, SLICES, STACKS);
       gl.glPopMatrix();
        
      }
           
      
      public void angust (GL gl, GLU glu){
        gl.glPushMatrix();
      set_black_material(gl);
     
         gl.glTranslatef(-0.38f, -.00099f, .88f);   
         gl.glRotatef(90, 0, 1, 0);
          
       glu.gluCylinder(q, .06, .06, .75, SLICES, STACKS);
       
        gl.glPopMatrix();
        
       
        
      }
      
      
      public void draw_body2 (GL gl, GLU glu, boolean angry, boolean O){
          
       gl.glPushMatrix();
       set_white_material(gl);
        gl.glTranslatef(0.0f, 0.3f, .15f);        
        glu.gluSphere(q, .85, SLICES, STACKS);
          set_body_material(gl);    
       
       
     
           gl.glTranslatef(0.4f, .4f, .8f); 
         glu.gluSphere(q, .25, SLICES, STACKS);
          gl.glTranslatef(-.8f, 0f, .0f); 
        glu.gluSphere(q, .25, SLICES, STACKS);
       
      
//OJOS
          set_black_material(gl);
        gl.glTranslatef(.2f, -.8f, -.15f); 
        glu.gluSphere(q, .12, SLICES, STACKS);
        gl.glTranslatef(.4f, .0f, .0f); 
        glu.gluSphere(q, .12, SLICES, STACKS);
         set_white_material(gl);
         gl.glTranslatef(0f, -0.001f, .08f);  
        glu.gluSphere(q, .05, SLICES, STACKS);
        gl.glTranslatef(-.4f, -0f, .0f); 
        glu.gluSphere(q, .05, SLICES, STACKS);
       
        
        
      
        
        
        
        //boca
          set_black_material(gl);
          gl.glPushMatrix();
          gl.glTranslatef(.0f, -.3f, -.478f);
           gl.glRotatef(90, 0f, 1f, 0f);
//        glu.gluCylinder(q, .1, .1, .4, SLICES, STACKS);
          
        gl.glPopMatrix();
        
    }
      
         public void draw_box (GL gl, GLU glu){
         gl.glPushMatrix();
        //set_transparent_material(gl, 0.005f);
        set_Yellow_material(gl);
        box(gl);
        gl.glPopMatrix();
    
    }    
            public void draw_body3 (GL gl, GLU glu, boolean angry, boolean O){
          
       gl.glPushMatrix();
       set_white_material(gl);
        gl.glTranslatef(0.0f, 0.3f, .15f);        
        glu.gluSphere(q, .85, SLICES, STACKS);
          //set_body_material(gl);    
       
       
     
           gl.glTranslatef(0.4f, .4f, .8f); 
         glu.gluSphere(q, .25, SLICES, STACKS);
          gl.glTranslatef(-.8f, 0f, .0f); 
        glu.gluSphere(q, .25, SLICES, STACKS);
       
//OJOS
          set_black_material(gl);
        gl.glTranslatef(.2f, -.8f, -.15f); 
        glu.gluSphere(q, .12, SLICES, STACKS);
        gl.glTranslatef(.4f, .0f, .0f); 
        glu.gluSphere(q, .12, SLICES, STACKS);
         set_white_material(gl);
         
         gl.glTranslatef(0f, -0.08f, .05f); 
        glu.gluSphere(q, .05, SLICES, STACKS);
        gl.glTranslatef(-.4f, -0f, .0f); 
        glu.gluSphere(q, .05, SLICES, STACKS);
       
       
        //boca
          set_black_material(gl);
          gl.glPushMatrix();
          gl.glTranslatef(.0f, -.3f, -.478f);
           gl.glRotatef(90, 0f, 1f, 0f);
//        glu.gluCylinder(q, .1, .1, .4, SLICES, STACKS);
          
        gl.glPopMatrix();
        
    }
      
              public void draw_orejas (GL gl, GLU glu, boolean angry, boolean O){
        
       gl.glPushMatrix();
        set_white_material(gl);
        gl.glTranslatef(0.0f, 0.3f, .15f);        
        glu.gluSphere(q, .85, SLICES, STACKS);
         // set_body_material(gl);    
       
       
     
        gl.glTranslatef(0.5f, .4f, .9f); 
        glu.gluSphere(q, .25, SLICES, STACKS);
          gl.glTranslatef(-1f, 0f, .0f); 
        glu.gluSphere(q, .25, SLICES, STACKS);
       
//OJOS
          set_black_material(gl);
        gl.glTranslatef(.2f, -.8f, -.15f); 
//        glu.gluSphere(q, .12, SLICES, STACKS);
        gl.glTranslatef(.4f, .0f, .0f); 
//        glu.gluSphere(q, .12, SLICES, STACKS);
//         set_white_material(gl);
         
//         gl.glTranslatef(0f, -0.08f, .05f); 
//        glu.gluSphere(q, .05, SLICES, STACKS);
//        gl.glTranslatef(-.4f, -0f, .0f); 
//        glu.gluSphere(q, .05, SLICES, STACKS);
       
       
        //boca
          set_black_material(gl);
          gl.glPushMatrix();
          gl.glTranslatef(.0f, -.3f, -.478f);
           gl.glRotatef(90, 0f, 1f, 0f);
//        glu.gluCylinder(q, .1, .1, .4, SLICES, STACKS);
          
        gl.glPopMatrix();
    }
      
      
       public void cachetes (GL gl, GLU glu, boolean g){
       gl.glPushMatrix();
       if (g){
           set_black_material(gl);
           
       }else{
        set_Yellow_material(gl);}
           
          gl.glTranslatef(-.4f, -.25f, .6f);
        glu.gluSphere(q, .1, SLICES, STACKS);
        
         gl.glPopMatrix();
          gl.glPushMatrix();
           
          gl.glTranslatef(.4f, -.25f, .6f);
        glu.gluSphere(q, .1, SLICES, STACKS);
        
         gl.glPopMatrix();
       
       }
       public void draw_mouth (GL gl, GLU glu){
                 gl.glPushMatrix();
           set_black_material(gl);
          gl.glRotatef(135, 1, 0, 0);
           gl.glTranslatef(0f, .02f, -.3f);
       draw_torus(gl, .65f, .08f, SLICES, STACKS);
       gl.glTranslatef(0f, .62f, -.18f);
       glu.gluSphere(q, .1, SLICES, STACKS);
       gl.glPopMatrix();
       }
       
       public void draw_mouth2 (GL gl, GLU glu){
                 gl.glPushMatrix();
           set_black_material(gl);
          gl.glRotatef(135, 1, 0, 0);
           gl.glTranslatef(0f, -.02f, -.3f);
       glu.gluSphere(q, .1, SLICES, STACKS);
       gl.glTranslatef(0f, .62f, .009f);
       glu.gluSphere(q, .15, SLICES, STACKS);
       gl.glPopMatrix();
       
       gl.glPushMatrix();
           set_black_material(gl);
          gl.glRotatef(135, 1, 0, 0);
           gl.glTranslatef(0f, .02f, -.3f);
//       draw_torus(gl, .65f, .08f, SLICES, STACKS);
       gl.glTranslatef(0f, .62f, -.18f);
       glu.gluSphere(q, .1, SLICES, STACKS);
       gl.glPopMatrix();
       }
       
       
      
      public void draw_feets (GL gl, GLU glu){
          gl.glPushMatrix();
          set_white_material(gl);
            gl.glTranslatef(.3f, -.1f, -.6f);
          glu.gluSphere(q, .25, SLICES, STACKS);
          gl.glTranslatef(-.6f, 0f, 0f);
          glu.gluSphere(q, .25, SLICES, STACKS);
           gl.glPopMatrix();
           
       } 
     
      public void draw_feets2 (GL gl, GLU glu){
          gl.glPushMatrix();
          set_white_material(gl);
            gl.glTranslatef(.3f, .3f, -.6f);
          glu.gluSphere(q, .25, SLICES, STACKS);
          gl.glTranslatef(-.6f, 0f, 0f);
          glu.gluSphere(q, .25, SLICES, STACKS);
           gl.glPopMatrix();
           
       }
      
      public void draw_feets3 (GL gl, GLU glu){
          gl.glPushMatrix();
          set_white_material(gl);
           
            gl.glTranslatef(.3f, -.6f, -0f);
          glu.gluSphere(q, .25, SLICES, STACKS);
          gl.glTranslatef(-.6f, 0f, 0f);
          glu.gluSphere(q, .25, SLICES, STACKS);
           gl.glPopMatrix();
           
           
       }
      
       public void draw_arms (GL gl, GLU glu){
          gl.glPushMatrix();
          set_black_material(gl);
           
          gl.glTranslatef(-.35f, -.4f, .4f);
          glu.gluSphere(q, .06, SLICES, STACKS);
           gl.glRotatef(105, 0, 1, 0);
             gl.glRotatef(20, 1, 0, 0);
              
             
         
            glu.gluCylinder(q, .06, .06, .35, SLICES, STACKS);
             glu.gluSphere(q, .06, SLICES, STACKS);
         
           gl.glPopMatrix();
            gl.glPushMatrix();
          set_black_material(gl);
          gl.glTranslatef(.35f, -.4f, .4f);
           gl.glRotatef(-105, 0, 1, 0);
             gl.glRotatef(20, 1, 0, 0);
             glu.gluSphere(q, .06, SLICES, STACKS);
          
            glu.gluCylinder(q, .06, .06, .35, SLICES, STACKS);
             glu.gluSphere(q, .06, SLICES, STACKS);
         
           gl.glPopMatrix();
           
       }
       public void draw_arms2 (GL gl, GLU glu){
          gl.glPushMatrix();
          set_black_material(gl);
           
          gl.glTranslatef(-.35f, -.4f, .4f);
          glu.gluSphere(q, .06, SLICES, STACKS);
           gl.glRotatef(180, 0, 1, 0);
             gl.glRotatef(20, 1, 0, 0);
              
             
         
            glu.gluCylinder(q, .06, .06, .35, SLICES, STACKS);
             glu.gluSphere(q, .06, SLICES, STACKS);
         
           gl.glPopMatrix();
            gl.glPushMatrix();
          set_black_material(gl);
          gl.glTranslatef(.35f, -.4f, .4f);
           gl.glRotatef(-180, 0, 1, 0);
             gl.glRotatef(20, 1, 0, 0);
             glu.gluSphere(q, .06, SLICES, STACKS);
          
            glu.gluCylinder(q, .06, .06, .35, SLICES, STACKS);
             glu.gluSphere(q, .06, SLICES, STACKS);
         
           gl.glPopMatrix();
           
       }
       
        public void draw_arms3 (GL gl, GLU glu){
          gl.glPushMatrix();
          set_black_material(gl);
           
          gl.glTranslatef(-.35f, -.4f, .4f);
          glu.gluSphere(q, .06, SLICES, STACKS);
           gl.glRotatef(0, 0, 1, 0);
             gl.glRotatef(0, 1, 0, 0);
                
             
         
            glu.gluCylinder(q, .06, .06, .35, SLICES, STACKS);
             glu.gluSphere(q, .06, SLICES, STACKS);
         
           gl.glPopMatrix();
            gl.glPushMatrix();
          set_black_material(gl);
          gl.glTranslatef(.35f, -.4f, .4f);
           gl.glRotatef(0, 0, 1, 0);
             gl.glRotatef(0, 1, 0, 0);
             glu.gluSphere(q, .06, SLICES, STACKS);
          
            glu.gluCylinder(q, .06, .06, .35, SLICES, STACKS);
             glu.gluSphere(q, .06, SLICES, STACKS);
         
           gl.glPopMatrix();
           
       }
       
       
       public void draw_tail (GL gl, GLU glu){
           set_body_material(gl);
           //set_white_material(gl);
          gl.glPushMatrix();
          set_body_material(gl);
          gl.glTranslatef(.0f, 1f, -.8f);
          gl.glRotatef(45, 0, 1, 0);
          gl.glRotatef(-30, 1, 0, 0);
          glu.gluCylinder(q, .01, .3, 1.7, SLICES, STACKS);
         set_Yellow_material(gl);
          gl.glTranslatef(.0f, 0f, 1.7f);
           set_Yellow_material(gl);
           glu.gluDisk(q, 0f, .3, SLICES, STACKS);
           gl.glTranslatef(.0f, 0f, .01f);
           set_Yellow_material(gl);
           glu.gluDisk(q, 0f, .3, SLICES, STACKS);
           set_Yellow_material(gl); 
           gl.glTranslatef(.0f, 0f, .01f);
           
           glu.gluDisk(q, 0f, .3, SLICES, STACKS);
          gl.glTranslatef(.0f, 0f, .01f);
           
           glu.gluDisk(q, 0f, .3, SLICES, STACKS);
           gl.glTranslatef(.0f, 0f, .01f);
           
           glu.gluDisk(q, 0f, .3, SLICES, STACKS);
           gl.glTranslatef(.0f, 0f, .01f);
           
           glu.gluDisk(q, 0f, .3, SLICES, STACKS);
           gl.glTranslatef(.0f, 0f, .01f);
           
           glu.gluDisk(q, 0f, .3, SLICES, STACKS);
           gl.glTranslatef(.0f, 0f, .01f);
           
           glu.gluDisk(q, 0f, .3, SLICES, STACKS);
           gl.glTranslatef(.0f, 0f, .01f);
           
           glu.gluDisk(q, 0f, .3, SLICES, STACKS);gl.glTranslatef(.0f, 0f, .01f);
           
           glu.gluDisk(q, 0f, .3, SLICES, STACKS);
           gl.glTranslatef(.0f, 0f, .01f);
           
           glu.gluDisk(q, 0f, .3, SLICES, STACKS);
           gl.glTranslatef(.0f, 0f, .01f);
           
           glu.gluDisk(q, 0f, .3, SLICES, STACKS);
           gl.glTranslatef(.0f, 0f, .01f);
           
           glu.gluDisk(q, 0f, .3, SLICES, STACKS);
           gl.glTranslatef(.0f, 0f, .01f);
           
           glu.gluDisk(q, 0f, .3, SLICES, STACKS);
           gl.glTranslatef(.0f, 0f, .01f);
           
           glu.gluDisk(q, 0f, .3, SLICES, STACKS);
           
          
           gl.glPopMatrix();
           
       }
       
       public void draw_tail2 (GL gl, GLU glu){
           
           //set_black_material(gl);
          gl.glPushMatrix();
          set_body_material(gl);
          gl.glTranslatef(.0f, 1f, -.8f);
          gl.glRotatef(90, 0, 1, 0);
          gl.glRotatef(150, 1, 0, 0);
          glu.gluCylinder(q, .01, .3, 1.7, SLICES, STACKS);
          set_red_material(gl);
          gl.glTranslatef(.0f, 0f, 1.7f);
           set_red_material(gl);
           glu.gluDisk(q, 0f, .3, SLICES, STACKS);
           gl.glTranslatef(.0f, 0f, .01f);
            set_red_material(gl);
           glu.gluDisk(q, 0f, .3, SLICES, STACKS);
            set_red_material(gl);
           gl.glTranslatef(.0f, 0f, .01f);
           
           glu.gluDisk(q, 0f, .3, SLICES, STACKS);
          gl.glTranslatef(.0f, 0f, .01f);
           
           glu.gluDisk(q, 0f, .3, SLICES, STACKS);
           gl.glTranslatef(.0f, 0f, .01f);
           
           glu.gluDisk(q, 0f, .3, SLICES, STACKS);
           gl.glTranslatef(.0f, 0f, .01f);
           
           glu.gluDisk(q, 0f, .3, SLICES, STACKS);
           gl.glTranslatef(.0f, 0f, .01f);
           
           glu.gluDisk(q, 0f, .3, SLICES, STACKS);
           gl.glTranslatef(.0f, 0f, .01f);
           
           glu.gluDisk(q, 0f, .3, SLICES, STACKS);
           gl.glTranslatef(.0f, 0f, .01f);
           
           glu.gluDisk(q, 0f, .3, SLICES, STACKS);gl.glTranslatef(.0f, 0f, .01f);
           
           glu.gluDisk(q, 0f, .3, SLICES, STACKS);
           gl.glTranslatef(.0f, 0f, .01f);
           
           glu.gluDisk(q, 0f, .3, SLICES, STACKS);
           gl.glTranslatef(.0f, 0f, .01f);
           
           glu.gluDisk(q, 0f, .3, SLICES, STACKS);
           gl.glTranslatef(.0f, 0f, .01f);
           
           glu.gluDisk(q, 0f, .3, SLICES, STACKS);
           gl.glTranslatef(.0f, 0f, .01f);
           
           glu.gluDisk(q, 0f, .3, SLICES, STACKS);
           gl.glTranslatef(.0f, 0f, .01f);
           
           glu.gluDisk(q, 0f, .3, SLICES, STACKS);
           
          
           gl.glPopMatrix();
           
       }

 public void draw_tail3 (GL gl, GLU glu){
     
          
           //set_black_material(gl);
          gl.glPushMatrix();
           set_body_material(gl);
          gl.glTranslatef(.0f, 1f, -.8f);
          gl.glRotatef(90, 0, 1, 0);
          gl.glRotatef(-30, 1, 0, 0);
          glu.gluCylinder(q, .01, .3, 1.7, SLICES, STACKS);
          set_red_material(gl);
          gl.glTranslatef(.0f, 0f, 1.7f);
           set_red_material(gl);
           glu.gluDisk(q, 0f, .3, SLICES, STACKS);
           gl.glTranslatef(.0f, 0f, .01f);
            set_red_material(gl);
           glu.gluDisk(q, 0f, .3, SLICES, STACKS);
            set_red_material(gl);
           gl.glTranslatef(.0f, 0f, .01f);
           
           glu.gluDisk(q, 0f, .3, SLICES, STACKS);
          gl.glTranslatef(.0f, 0f, .01f);
           
           glu.gluDisk(q, 0f, .3, SLICES, STACKS);
           gl.glTranslatef(.0f, 0f, .01f);
           
           glu.gluDisk(q, 0f, .3, SLICES, STACKS);
           gl.glTranslatef(.0f, 0f, .01f);
           
           glu.gluDisk(q, 0f, .3, SLICES, STACKS);
           gl.glTranslatef(.0f, 0f, .01f);
           
           glu.gluDisk(q, 0f, .3, SLICES, STACKS);
           gl.glTranslatef(.0f, 0f, .01f);
           
           glu.gluDisk(q, 0f, .3, SLICES, STACKS);
           gl.glTranslatef(.0f, 0f, .01f);
           
           glu.gluDisk(q, 0f, .3, SLICES, STACKS);gl.glTranslatef(.0f, 0f, .01f);
           
           glu.gluDisk(q, 0f, .3, SLICES, STACKS);
           gl.glTranslatef(.0f, 0f, .01f);
           
           glu.gluDisk(q, 0f, .3, SLICES, STACKS);
           gl.glTranslatef(.0f, 0f, .01f);
           
           glu.gluDisk(q, 0f, .3, SLICES, STACKS);
           gl.glTranslatef(.0f, 0f, .01f);
           
           glu.gluDisk(q, 0f, .3, SLICES, STACKS);
           gl.glTranslatef(.0f, 0f, .01f);
           
           glu.gluDisk(q, 0f, .3, SLICES, STACKS);
           gl.glTranslatef(.0f, 0f, .01f);
           
           glu.gluDisk(q, 0f, .3, SLICES, STACKS);
           
          
           gl.glPopMatrix();
           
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
  
  
    public void box (GL gl){
        gl.glBegin(GL.GL_POLYGON);/* f1: front */
            gl.glNormal3f(-1.0f,0.0f,0.0f);
            gl.glVertex3f(0.0f,0.0f,0.0f);
            gl.glVertex3f(0.0f,0.0f,1.0f);
            gl.glVertex3f(1.0f,0.0f,1.0f);
            gl.glVertex3f(1.0f,0.0f,0.0f);
          gl.glEnd();
          gl.glBegin(GL.GL_POLYGON);/* f2: bottom */
            gl.glNormal3f(0.0f,0.0f,-1.0f);
            gl.glVertex3f(0.0f,0.0f,0.0f);
            gl.glVertex3f(1.0f,0.0f,0.0f);
            gl.glVertex3f(1.0f,1.0f,0.0f);
            gl.glVertex3f(0.0f,1.0f,0.0f);
          gl.glEnd();
          gl.glBegin(GL.GL_POLYGON);/* f3:back */
            gl.glNormal3f(1.0f,0.0f,0.0f);
            gl.glVertex3f(1.0f,1.0f,0.0f);
            gl.glVertex3f(1.0f,1.0f,1.0f);
            gl.glVertex3f(0.0f,1.0f,1.0f);
            gl.glVertex3f(0.0f,1.0f,0.0f);
          gl.glEnd();
          gl.glBegin(GL.GL_POLYGON);/* f4: top */
            gl.glNormal3f(0.0f,0.0f,1.0f);
            gl.glVertex3f(1.0f,1.0f,1.0f);
            gl.glVertex3f(1.0f,0.0f,1.0f);
            gl.glVertex3f(0.0f,0.0f,1.0f);
            gl.glVertex3f(0.0f,1.0f,1.0f);
          gl.glEnd();
          gl.glBegin(GL.GL_POLYGON);/* f5: left */
            gl.glNormal3f(0.0f,1.0f,0.0f);
            gl.glVertex3f(0.0f,0.0f,0.0f);
            gl.glVertex3f(0.0f,1.0f,0.0f);
            gl.glVertex3f(0.0f,1.0f,1.0f);
            gl.glVertex3f(0.0f,0.0f,1.0f);
          gl.glEnd();
          gl.glBegin(GL.GL_POLYGON);/* f6: right */
            gl.glNormal3f(0.0f,-1.0f,0.0f);
            gl.glVertex3f(1.0f,0.0f,0.0f);
            gl.glVertex3f(1.0f,0.0f,1.0f);
            gl.glVertex3f(1.0f,1.0f,1.0f);
            gl.glVertex3f(1.0f,1.0f,0.0f);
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
    
}
