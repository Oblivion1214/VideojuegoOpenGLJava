/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package org.yourorghere;

import com.sun.opengl.util.texture.Texture;
import javax.media.opengl.GL;
import javax.media.opengl.glu.GLU;
import javax.media.opengl.glu.GLUquadric;

/**
 *
 * @author user
 */
public class Objetos {
    
    private static final int SLICES=40; //subdiviciones de la figura
    private static final int STACKS=40;
    private GLUquadric q=null;// siempre en nulo
    private static int mvt=0;

    public Objetos() {
    }
    
    
    public void draw_jerry (GL gl, boolean caminar,boolean saltar,boolean levantar_brazos,boolean levantar_pie,boolean mover_orejas,boolean enojado,boolean triste){
        GLU glu = new GLU();
        q=glu.gluNewQuadric();
        glu.gluQuadricDrawStyle(q, GLU.GLU_FILL);
        glu.gluQuadricOrientation(q, GLU.GLU_OUTSIDE);
        glu.gluQuadricNormals(q, GLU.GLU_SMOOTH);
        
        if(caminar){
            draw_piernas(gl, glu,'C',false);
            draw_brazo_der(gl,glu,'C');
            draw_brazo_izq(gl,glu,'C');
            draw_cuerpo(gl, glu,' ');
            draw_cara(gl, glu,' ',' ');
            draw_orejas(gl, glu,' ');
            gl.glTranslatef(-0.2f,0.0f ,-0.22f);
        gl.glScalef(0.5f, 0.5f, 0.5f);
            draw_box(gl, glu);
        }
        //saltar
        else if(saltar){
            gl.glTranslatef(0f,0.5f ,0f);
            draw_cara(gl, glu,' ',' ');
            draw_brazo_izq(gl, glu,'S');
            draw_brazo_der(gl,glu,'S');
            draw_cuerpo(gl, glu,'S');
            draw_orejas(gl, glu,'S');
            draw_piernas(gl, glu,'S',false);
            gl.glTranslatef(-0.2f,0.0f ,-0.22f);
        gl.glScalef(0.5f, 0.5f, 0.5f);
            draw_box(gl, glu);
        }
        else if(levantar_brazos){
            draw_orejas(gl, glu,' ');
            draw_brazo_der(gl,glu,'L');
            draw_cara(gl, glu,' ',' ');
            draw_brazo_izq(gl, glu,'L');
            draw_cuerpo(gl, glu,' ');
            draw_piernas(gl, glu,' ',false);
            gl.glTranslatef(-0.2f,0.0f ,-0.22f);
        gl.glScalef(0.5f, 0.5f, 0.5f);
            draw_box(gl, glu);
        }
        else if(levantar_pie){
            draw_piernas(gl, glu,'P',false);
            draw_cara(gl, glu,' ',' ');
        draw_brazo_izq(gl, glu,' ');
        draw_brazo_der(gl,glu,' ');
        draw_cuerpo(gl, glu,' ');
        draw_orejas(gl, glu,' ');
        gl.glTranslatef(-0.2f,0.0f ,-0.22f);
        gl.glScalef(0.5f, 0.5f, 0.5f);
        draw_box(gl, glu);
        }
        else if(mover_orejas){
            draw_orejas(gl, glu, 'O');
            draw_cara(gl, glu,' ',' ');
            draw_brazo_izq(gl, glu,' ');
            draw_brazo_der(gl,glu,' ');
            draw_cuerpo(gl, glu,' ');
            draw_piernas(gl, glu,' ',false);
            gl.glTranslatef(-0.2f,0.0f ,-0.22f);
        gl.glScalef(0.5f, 0.5f, 0.5f);
            draw_box(gl, glu);
        }
        else if(enojado){
            draw_cara(gl, glu,'E',' ');
        draw_brazo_izq(gl, glu,' ');
        draw_brazo_der(gl,glu,' ');
        draw_cuerpo(gl, glu,' ');
        draw_orejas(gl, glu,' ');
        draw_piernas(gl, glu,' ',false);
        gl.glTranslatef(-0.2f,0.0f ,-0.22f);
        gl.glScalef(0.5f, 0.5f, 0.5f);
        draw_box(gl, glu);
        }
        else if(triste){
            draw_cara(gl, glu,' ','T');
        draw_brazo_izq(gl, glu,' ');
        draw_brazo_der(gl,glu,' ');
        draw_cuerpo(gl, glu,' ');
        draw_orejas(gl, glu,' ');
        draw_piernas(gl, glu,' ',false);
        gl.glTranslatef(-0.2f,0.0f ,-0.22f);
        gl.glScalef(0.5f, 0.5f, 0.5f);
        draw_box(gl, glu);
        }
        else{
        
        draw_cara(gl, glu,' ',' ');
        draw_brazo_izq(gl, glu,' ');
        draw_brazo_der(gl,glu,' ');
        draw_cuerpo(gl, glu,' ');
        draw_orejas(gl, glu,' ');
        draw_piernas(gl, glu,' ',false);
        gl.glTranslatef(-0.2f,0.0f ,-0.22f);
        gl.glScalef(0.5f, 0.5f, 0.5f);
        draw_box(gl, glu);
        
        }
    }
    
    public void draw_cara(GL gl,GLU glu,char e,char t ){
        if(e == 'E'){
           set_cafe_material(gl);
        gl.glPushMatrix();    
        gl.glTranslatef(0.0f, 0.0f, 0.0f); 
        glu.gluSphere(q, 0.52f, SLICES, STACKS);
        gl.glPopMatrix();
        //ojo iz
        set_blanco_material(gl);
        gl.glPushMatrix();    
        gl.glTranslatef(-0.146f, 0.23f, 0.40f); 
        glu.gluSphere(q, 0.10f, SLICES, STACKS);
        gl.glPopMatrix();
        gl.glPushMatrix();    
        gl.glTranslatef(-0.146f, 0.18f, 0.40f); 
        glu.gluSphere(q, 0.10f, SLICES, STACKS);
        gl.glPopMatrix();
        //ojo der
        gl.glPushMatrix();    
        gl.glTranslatef(0.146f, 0.23f, 0.40f); 
        glu.gluSphere(q, 0.10f, SLICES, STACKS);
        gl.glPopMatrix();
        gl.glPushMatrix();    
        gl.glTranslatef(0.146f, 0.18f, 0.40f); 
        glu.gluSphere(q, 0.10f, SLICES, STACKS);
        gl.glPopMatrix();
        //pupila izq
        set_red_material(gl);
        gl.glPushMatrix();    
        gl.glTranslatef(-0.156f, 0.18f, 0.48f); 
        glu.gluSphere(q, 0.04f, SLICES, STACKS);
        gl.glPopMatrix();
        //pupila der
        set_red_material(gl);
        gl.glPushMatrix();    
        gl.glTranslatef(0.156f, 0.18f, 0.48f); 
        glu.gluSphere(q, 0.04f, SLICES, STACKS);
        gl.glPopMatrix();
        //nariz
        set_blanco_material(gl);
        gl.glPushMatrix();
        gl.glTranslatef(0.0f, 0.0f, 0.24f);
        gl.glRotatef(93f, 1f, 0f, 0f);
        draw_torus(gl, 0.27f, 0.055f, SLICES, STACKS);
        gl.glPopMatrix();
        //boca
        set_black_material(gl);
        gl.glPushMatrix();
        gl.glTranslatef(0f, -0.25f, 0.31f);        
        gl.glRotatef(265f, 1f, 0f, 0f);
        glu.gluCylinder(q, 0.18, 0.26, 0.16, SLICES, STACKS);
        gl.glPopMatrix();
        //lengua
        set_red_material(gl);
        gl.glPushMatrix();    
        gl.glTranslatef(0f, -0.13f, 0.48f); 
        glu.gluSphere(q, 0.07f, SLICES, STACKS);
        gl.glPopMatrix();
        //bigotes der
            set_red_material(gl);
        gl.glPushMatrix();
        gl.glTranslatef(0.0f, 0f, 0.52f);        
        gl.glRotatef(90f, 0f, 1f, 0f);
        glu.gluCylinder(q, 0.01, 0.01, 0.5, SLICES, STACKS);
        gl.glPopMatrix();
        gl.glPushMatrix();
        gl.glTranslatef(0.0f, 0f, 0.52f);        
        gl.glRotatef(90f, 0f, 1f, 0f);
        gl.glRotatef(10f, 1f, 0f, 0f);
        glu.gluCylinder(q, 0.01, 0.01, 0.5, SLICES, STACKS);
        gl.glPopMatrix();
        // bigotes izq
        gl.glPushMatrix();
        gl.glTranslatef(0.0f, 0f, 0.52f);        
        gl.glRotatef(270f, 0f, 1f, 0f);
        glu.gluCylinder(q, 0.01, 0.01, 0.5, SLICES, STACKS);
        gl.glPopMatrix();
        gl.glPushMatrix();
        gl.glTranslatef(0.0f, 0f, 0.52f);        
        gl.glRotatef(270f, 0f, 1f, 0f);
        gl.glRotatef(10f, 1f, 0f, 0f);
        glu.gluCylinder(q, 0.01, 0.01, 0.5, SLICES, STACKS);
        gl.glPopMatrix();
        //pestañas der
        set_black_material(gl);
        gl.glPushMatrix();
        gl.glTranslatef(-0.13f, .38f, 0.40f);        
        gl.glRotatef(90f, 1f, 0f, 0f);
        gl.glRotatef(10f, 0f, 0f, 1f);
        glu.gluCylinder(q, 0.01, 0.01, 0.07, SLICES, STACKS);
        gl.glPopMatrix();
        gl.glPushMatrix();
        gl.glTranslatef(-0.19f, 0.38f, 0.40f);        
        gl.glRotatef(90f, 1f, 0f, 0f);
        gl.glRotatef(10f, 0f, 0f, 1f);
        gl.glRotatef(10f, 0f, 1f, 0f);
        glu.gluCylinder(q, 0.01, 0.01, 0.07, SLICES, STACKS);
        gl.glPopMatrix();
        //pestañas izq
        set_black_material(gl);
        gl.glPushMatrix();
        gl.glTranslatef(0.13f, .38f, 0.40f);        
        gl.glRotatef(90f, 1f, 0f, 0f);
        gl.glRotatef(10f, 0f, 0f, 1f);
        glu.gluCylinder(q, 0.01, 0.01, 0.07, SLICES, STACKS);
        gl.glPopMatrix();
        gl.glPushMatrix();
        gl.glTranslatef(0.19f, 0.38f, 0.40f);        
        gl.glRotatef(90f, 1f, 0f, 0f);
        gl.glRotatef(10f, 0f, 0f, 1f);
        gl.glRotatef(-15f, 0f, 1f, 0f);
        glu.gluCylinder(q, 0.01, 0.01, 0.07, SLICES, STACKS);
        gl.glPopMatrix();
        //ceja izq
        set_red_material(gl);
        gl.glPushMatrix();
        gl.glTranslatef(0.14f, 0.35f, 0.24f);
        gl.glRotatef(0f, 1f, 0f, 0f);
        draw_torus(gl, 0.05f, 0.055f, SLICES, STACKS);
        gl.glPopMatrix();
        //ceja der
        set_red_material(gl);
        gl.glPushMatrix();
        gl.glTranslatef(-0.14f, 0.35f, 0.24f);
        gl.glRotatef(0f, 1f, 0f, 0f);
        draw_torus(gl, 0.05f, 0.055f, SLICES, STACKS);
        gl.glPopMatrix(); 
        }
        else if(t=='T'){
           set_cafe_material(gl);
        gl.glPushMatrix();    
        gl.glTranslatef(0.0f, 0.0f, 0.0f); 
        glu.gluSphere(q, 0.52f, SLICES, STACKS);
        gl.glPopMatrix();
        //ojo iz
        set_blanco_material(gl);
        gl.glPushMatrix();    
        gl.glTranslatef(-0.146f, 0.20f, 0.40f); 
        glu.gluSphere(q, 0.10f, SLICES, STACKS);
        gl.glPopMatrix();
        gl.glPushMatrix();    
        gl.glTranslatef(-0.146f, 0.18f, 0.40f); 
        glu.gluSphere(q, 0.10f, SLICES, STACKS);
        gl.glPopMatrix();
        //ojo der
        gl.glPushMatrix();    
        gl.glTranslatef(0.146f, 0.20f, 0.40f); 
        glu.gluSphere(q, 0.10f, SLICES, STACKS);
        gl.glPopMatrix();
        gl.glPushMatrix();    
        gl.glTranslatef(0.146f, 0.18f, 0.40f); 
        glu.gluSphere(q, 0.10f, SLICES, STACKS);
        gl.glPopMatrix();
        //pupila izq
        set_black_material(gl);
        gl.glPushMatrix();    
        gl.glTranslatef(-0.156f, 0.17f, 0.48f); 
        glu.gluSphere(q, 0.04f, SLICES, STACKS);
        gl.glPopMatrix();
        //pupila der
        set_black_material(gl);
        gl.glPushMatrix();    
        gl.glTranslatef(0.156f, 0.17f, 0.48f); 
        glu.gluSphere(q, 0.04f, SLICES, STACKS);
        gl.glPopMatrix();
        //nariz
        set_blanco_material(gl);
        gl.glPushMatrix();
        gl.glTranslatef(0.0f, 0.0f, 0.24f);
        gl.glRotatef(93f, 1f, 0f, 0f);
        draw_torus(gl, 0.27f, 0.055f, SLICES, STACKS);
        gl.glPopMatrix();
        //boca
        set_black_material(gl);
        gl.glPushMatrix();
        gl.glTranslatef(0f, -0.25f, 0.31f);        
        gl.glRotatef(265f, 1f, 0f, 0f);
        glu.gluCylinder(q, 0.18, 0.26, 0.16, SLICES, STACKS);
        gl.glPopMatrix();
        //lengua
        set_red_material(gl);
        gl.glPushMatrix();    
        gl.glTranslatef(0f, -0.13f, 0.48f); 
        glu.gluSphere(q, 0.07f, SLICES, STACKS);
        gl.glPopMatrix();
        //bigotes der
            set_black_material(gl);
        gl.glPushMatrix();
        gl.glTranslatef(0.0f, 0f, 0.52f);        
        gl.glRotatef(85f, 0f, 1f, 0f);
        glu.gluCylinder(q, 0.01, 0.01, 0.5, SLICES, STACKS);
        gl.glPopMatrix();
        gl.glPushMatrix();
        gl.glTranslatef(0.0f, 0f, 0.52f);        
        gl.glRotatef(85f, 0f, 1f, 0f);
        gl.glRotatef(15f, 1f, 0f, 0f);
        glu.gluCylinder(q, 0.01, 0.01, 0.5, SLICES, STACKS);
        gl.glPopMatrix();
        // bigotes izq
        gl.glPushMatrix();
        gl.glTranslatef(0.0f, 0f, 0.52f);        
        gl.glRotatef(265f, 0f, 1f, 0f);
        glu.gluCylinder(q, 0.01, 0.01, 0.5, SLICES, STACKS);
        gl.glPopMatrix();
        gl.glPushMatrix();
        gl.glTranslatef(0.0f, 0f, 0.52f);        
        gl.glRotatef(265f, 0f, 1f, 0f);
        gl.glRotatef(15f, 1f, 0f, 0f);
        glu.gluCylinder(q, 0.01, 0.01, 0.5, SLICES, STACKS);
        gl.glPopMatrix();
        //pestañas der
        set_black_material(gl);
        gl.glPushMatrix();
        gl.glTranslatef(-0.13f, .38f, 0.40f);        
        gl.glRotatef(90f, 1f, 0f, 0f);
        gl.glRotatef(10f, 0f, 0f, 1f);
        glu.gluCylinder(q, 0.01, 0.01, 0.07, SLICES, STACKS);
        gl.glPopMatrix();
        gl.glPushMatrix();
        gl.glTranslatef(-0.19f, 0.38f, 0.40f);        
        gl.glRotatef(90f, 1f, 0f, 0f);
        gl.glRotatef(10f, 0f, 0f, 1f);
        gl.glRotatef(10f, 0f, 1f, 0f);
        glu.gluCylinder(q, 0.01, 0.01, 0.07, SLICES, STACKS);
        gl.glPopMatrix();
        //pestañas izq
        set_black_material(gl);
        gl.glPushMatrix();
        gl.glTranslatef(0.13f, .38f, 0.40f);        
        gl.glRotatef(90f, 1f, 0f, 0f);
        gl.glRotatef(10f, 0f, 0f, 1f);
        glu.gluCylinder(q, 0.01, 0.01, 0.07, SLICES, STACKS);
        gl.glPopMatrix();
        gl.glPushMatrix();
        gl.glTranslatef(0.19f, 0.38f, 0.40f);        
        gl.glRotatef(90f, 1f, 0f, 0f);
        gl.glRotatef(10f, 0f, 0f, 1f);
        gl.glRotatef(-15f, 0f, 1f, 0f);
        glu.gluCylinder(q, 0.01, 0.01, 0.07, SLICES, STACKS);
        gl.glPopMatrix();
        //ceja izq
        set_black_material(gl);
        gl.glPushMatrix();
        gl.glTranslatef(0.14f, 0.35f, 0.24f);
        gl.glRotatef(0f, 1f, 0f, 0f);
        draw_torus(gl, 0.05f, 0.055f, SLICES, STACKS);
        gl.glPopMatrix();
        //ceja der
        set_black_material(gl);
        gl.glPushMatrix();
        gl.glTranslatef(-0.14f, 0.35f, 0.24f);
        gl.glRotatef(0f, 1f, 0f, 0f);
        draw_torus(gl, 0.05f, 0.055f, SLICES, STACKS);
        gl.glPopMatrix(); 
        }
        else{
        set_cafe_material(gl);
        gl.glPushMatrix();    
        gl.glTranslatef(0.0f, 0.0f, 0.0f); 
        glu.gluSphere(q, 0.52f, SLICES, STACKS);
        gl.glPopMatrix();
        //ojo iz
        set_blanco_material(gl);
        gl.glPushMatrix();    
        gl.glTranslatef(-0.146f, 0.23f, 0.40f); 
        glu.gluSphere(q, 0.10f, SLICES, STACKS);
        gl.glPopMatrix();
        gl.glPushMatrix();    
        gl.glTranslatef(-0.146f, 0.18f, 0.40f); 
        glu.gluSphere(q, 0.10f, SLICES, STACKS);
        gl.glPopMatrix();
        //ojo der
        gl.glPushMatrix();    
        gl.glTranslatef(0.146f, 0.23f, 0.40f); 
        glu.gluSphere(q, 0.10f, SLICES, STACKS);
        gl.glPopMatrix();
        gl.glPushMatrix();    
        gl.glTranslatef(0.146f, 0.18f, 0.40f); 
        glu.gluSphere(q, 0.10f, SLICES, STACKS);
        gl.glPopMatrix();
        //pupila izq
        set_black_material(gl);
        gl.glPushMatrix();    
        gl.glTranslatef(-0.156f, 0.18f, 0.48f); 
        glu.gluSphere(q, 0.04f, SLICES, STACKS);
        gl.glPopMatrix();
        //pupila der
        set_black_material(gl);
        gl.glPushMatrix();    
        gl.glTranslatef(0.156f, 0.18f, 0.48f); 
        glu.gluSphere(q, 0.04f, SLICES, STACKS);
        gl.glPopMatrix();
        //nariz
        set_blanco_material(gl);
        gl.glPushMatrix();
        gl.glTranslatef(0.0f, 0.0f, 0.24f);
        gl.glRotatef(93f, 1f, 0f, 0f);
        draw_torus(gl, 0.27f, 0.055f, SLICES, STACKS);
        gl.glPopMatrix();
        //boca
        set_black_material(gl);
        gl.glPushMatrix();
        gl.glTranslatef(0f, -0.25f, 0.31f);        
        gl.glRotatef(265f, 1f, 0f, 0f);
        glu.gluCylinder(q, 0.18, 0.26, 0.16, SLICES, STACKS);
        gl.glPopMatrix();
        //lengua
        set_red_material(gl);
        gl.glPushMatrix();    
        gl.glTranslatef(0f, -0.13f, 0.48f); 
        glu.gluSphere(q, 0.07f, SLICES, STACKS);
        gl.glPopMatrix();
        //bigotes der
        set_black_material(gl);
        gl.glPushMatrix();
        gl.glTranslatef(0.0f, 0f, 0.52f);        
        gl.glRotatef(90f, 0f, 1f, 0f);
        glu.gluCylinder(q, 0.01, 0.01, 0.5, SLICES, STACKS);
        gl.glPopMatrix();
        gl.glPushMatrix();
        gl.glTranslatef(0.0f, 0f, 0.52f);        
        gl.glRotatef(90f, 0f, 1f, 0f);
        gl.glRotatef(10f, 1f, 0f, 0f);
        glu.gluCylinder(q, 0.01, 0.01, 0.5, SLICES, STACKS);
        gl.glPopMatrix();
        // bigotes izq
        gl.glPushMatrix();
        gl.glTranslatef(0.0f, 0f, 0.52f);        
        gl.glRotatef(270f, 0f, 1f, 0f);
        glu.gluCylinder(q, 0.01, 0.01, 0.5, SLICES, STACKS);
        gl.glPopMatrix();
        gl.glPushMatrix();
        gl.glTranslatef(0.0f, 0f, 0.52f);        
        gl.glRotatef(270f, 0f, 1f, 0f);
        gl.glRotatef(10f, 1f, 0f, 0f);
        glu.gluCylinder(q, 0.01, 0.01, 0.5, SLICES, STACKS);
        gl.glPopMatrix();
        //pestañas der
        set_black_material(gl);
        gl.glPushMatrix();
        gl.glTranslatef(-0.13f, .38f, 0.40f);        
        gl.glRotatef(90f, 1f, 0f, 0f);
        gl.glRotatef(10f, 0f, 0f, 1f);
        glu.gluCylinder(q, 0.01, 0.01, 0.07, SLICES, STACKS);
        gl.glPopMatrix();
        gl.glPushMatrix();
        gl.glTranslatef(-0.19f, 0.38f, 0.40f);        
        gl.glRotatef(90f, 1f, 0f, 0f);
        gl.glRotatef(10f, 0f, 0f, 1f);
        gl.glRotatef(10f, 0f, 1f, 0f);
        glu.gluCylinder(q, 0.01, 0.01, 0.07, SLICES, STACKS);
        gl.glPopMatrix();
        //pestañas izq
        set_black_material(gl);
        gl.glPushMatrix();
        gl.glTranslatef(0.13f, .38f, 0.40f);        
        gl.glRotatef(90f, 1f, 0f, 0f);
        gl.glRotatef(10f, 0f, 0f, 1f);
        glu.gluCylinder(q, 0.01, 0.01, 0.07, SLICES, STACKS);
        gl.glPopMatrix();
        gl.glPushMatrix();
        gl.glTranslatef(0.19f, 0.38f, 0.40f);        
        gl.glRotatef(90f, 1f, 0f, 0f);
        gl.glRotatef(10f, 0f, 0f, 1f);
        gl.glRotatef(-15f, 0f, 1f, 0f);
        glu.gluCylinder(q, 0.01, 0.01, 0.07, SLICES, STACKS);
        gl.glPopMatrix();
        //ceja izq
        set_black_material(gl);
        gl.glPushMatrix();
        gl.glTranslatef(0.14f, 0.35f, 0.24f);
        gl.glRotatef(0f, 1f, 0f, 0f);
        draw_torus(gl, 0.05f, 0.055f, SLICES, STACKS);
        gl.glPopMatrix();
        //ceja der
        set_black_material(gl);
        gl.glPushMatrix();
        gl.glTranslatef(-0.14f, 0.35f, 0.24f);
        gl.glRotatef(0f, 1f, 0f, 0f);
        draw_torus(gl, 0.05f, 0.055f, SLICES, STACKS);
        gl.glPopMatrix();
        }
    }
        public void draw_orejas(GL gl,GLU glu,char c){
        
        if(c == 'O'){
          gl.glPushMatrix();
          gl.glTranslatef(-0.45f, 0.5f, 0.18f);        
        gl.glRotatef(160f, 1f, 0f, 0f);
        glu.gluDisk(q, 0f, .3, SLICES, STACKS);
        gl.glPopMatrix();
        set_rosa_material(gl);
        gl.glPushMatrix();
        gl.glTranslatef(-0.45f, 0.5f, 0.181f);        
        gl.glRotatef(160f, 1f, 0f, 0f);
        glu.gluDisk(q, 0f, .25, SLICES, STACKS);
        gl.glPopMatrix();
        set_dorado_material(gl);
        gl.glPushMatrix();
        gl.glTranslatef(0.45f, 0.5f, 0.18f);        
        gl.glRotatef(160f, 1f, 0f, 0f);
        glu.gluDisk(q, 0f, .3, SLICES, STACKS);
        gl.glPopMatrix();
        set_rosa_material(gl);
        gl.glPushMatrix();
        gl.glTranslatef(0.45f, 0.5f, 0.181f);        
        gl.glRotatef(160f, 1f, 0f, 0f);
        glu.gluDisk(q, 0f, .25, SLICES, STACKS);
        gl.glPopMatrix();
        }
        else{
        //oreja izq
        set_dorado_material(gl);
        gl.glPushMatrix();
        gl.glTranslatef(-0.45f, 0.5f, 0.18f);        
        gl.glRotatef(180f, 1f, 0f, 0f);
        glu.gluDisk(q, 0f, .3, SLICES, STACKS);
        gl.glPopMatrix();
        set_rosa_material(gl);
        gl.glPushMatrix();
        gl.glTranslatef(-0.45f, 0.5f, 0.181f);        
        gl.glRotatef(180f, 1f, 0f, 0f);
        glu.gluDisk(q, 0f, .25, SLICES, STACKS);
        gl.glPopMatrix();
        //oreja der
        set_dorado_material(gl);
        gl.glPushMatrix();
        gl.glTranslatef(0.45f, 0.5f, 0.18f);        
        gl.glRotatef(180f, 1f, 0f, 0f);
        glu.gluDisk(q, 0f, .3, SLICES, STACKS);
        gl.glPopMatrix();
        set_rosa_material(gl);
        gl.glPushMatrix();
        gl.glTranslatef(0.45f, 0.5f, 0.181f);        
        gl.glRotatef(180f, 1f, 0f, 0f);
        glu.gluDisk(q, 0f, .25, SLICES, STACKS);
        gl.glPopMatrix();
        }
    }
        public void draw_cuerpo(GL gl,GLU glu,char c){
        //cuerpo
        set_beige_material(gl);
        gl.glPushMatrix();
        gl.glTranslatef(0f, -0.50f, 0.0f);        
        gl.glRotatef(90f, 1f, 0f, 0f);
        glu.gluCylinder(q, 0.3, .3, 0.75, SLICES, STACKS);
        gl.glPopMatrix();
        //hombro izq
        set_cafe_material(gl);
        gl.glPushMatrix();    
        gl.glTranslatef(-0.1f, -0.7f, 0.0f); 
        glu.gluSphere(q, 0.35f, SLICES, STACKS);
        gl.glPopMatrix();
        // hombro der
        set_cafe_material(gl);
        gl.glPushMatrix();    
        gl.glTranslatef(0.1f, -0.7f, 0.0f); 
        glu.gluSphere(q, 0.35f, SLICES, STACKS);
        gl.glPopMatrix();
        //gluteo izq
        set_cafe_material(gl);
        gl.glPushMatrix();    
        gl.glTranslatef(-0.1f, -1.35f, 0.0f); 
        glu.gluSphere(q, 0.35f, SLICES, STACKS);
        gl.glPopMatrix();
        // gluteo der
        set_cafe_material(gl);
        gl.glPushMatrix();    
        gl.glTranslatef(0.1f, -1.35f, 0.0f); 
        glu.gluSphere(q, 0.35f, SLICES, STACKS);
        gl.glPopMatrix();
    }
        public void draw_brazo_izq(GL gl,GLU glu,char c){
        // brazo izq
        set_cafe_material(gl);
        
        if(c == 'L'){
            gl.glPushMatrix(); 
            gl.glTranslatef(-0.285f, -0.6f, 0.0f);        
            gl.glRotatef(90f, 1f, 0f, 0f);
            gl.glRotatef(-60f, 0f, 1f, 0f);
            glu.gluCylinder(q, 0.15, .15, 0.65, SLICES, STACKS);
            gl.glPopMatrix();
            gl.glPushMatrix();
            gl.glTranslatef(-0.9f, -0.95f, 0.0f); 
            glu.gluSphere(q, 0.148f, SLICES, STACKS);
            gl.glPopMatrix();
        }
        else if(c== 'C'){
            gl.glPushMatrix(); 
            gl.glTranslatef(-0.285f, -0.6f, 0.0f);        
            gl.glRotatef(90f, 1f, 0f, 0f);
            gl.glRotatef(-60f, 0f, 1f, 0f);
            glu.gluCylinder(q, 0.15, .15, 0.65, SLICES, STACKS);
            gl.glPopMatrix();
            gl.glPushMatrix();
            gl.glTranslatef(-0.9f, -0.95f, 0.0f); 
            glu.gluSphere(q, 0.148f, SLICES, STACKS);
            gl.glPopMatrix();
        }
        else{
            gl.glPushMatrix(); 
            gl.glTranslatef(-0.285f, -0.6f, 0.0f);        
            gl.glRotatef(90f, 1f, 0f, 0f);
            gl.glRotatef(-40f, 0f, 1f, 0f);
            glu.gluCylinder(q, 0.15, .15, 0.65, SLICES, STACKS);
            gl.glPopMatrix();
            gl.glPushMatrix();
            gl.glTranslatef(-0.7f, -1.1f, 0.0f); 
            glu.gluSphere(q, 0.148f, SLICES, STACKS);
            gl.glPopMatrix();
        }
             
        }
        public void draw_brazo_der(GL gl,GLU glu,char c){
        // brazo der
        if(c == 'L'){
        set_cafe_material(gl);
        gl.glPushMatrix();
        gl.glTranslatef(0.285f, -0.6f, 0.0f);        
        gl.glRotatef(90f, 1f, 0f, 0f);
        gl.glRotatef(80f, 0f, 1f, 0f);
        glu.gluCylinder(q, 0.15, .15, 0.65, SLICES, STACKS);
        gl.glPopMatrix();
        gl.glPushMatrix();    
        gl.glTranslatef(0.9f, -0.72f, 0.0f); 
        glu.gluSphere(q, 0.148f, SLICES, STACKS);
        gl.glPopMatrix();
        }else if(c == 'C'){
            set_cafe_material(gl);
        gl.glPushMatrix();
        gl.glTranslatef(0.285f, -0.6f, 0.0f);        
        gl.glRotatef(90f, 1f, 0f, 0f);
        gl.glRotatef(80f, 0f, 1f, 0f);
        glu.gluCylinder(q, 0.15, .15, 0.65, SLICES, STACKS);
        gl.glPopMatrix();
        gl.glPushMatrix();    
        gl.glTranslatef(0.9f, -0.72f, 0.0f); 
        glu.gluSphere(q, 0.148f, SLICES, STACKS);
        gl.glPopMatrix();
        }
        else{
        set_cafe_material(gl);
        gl.glPushMatrix();
        gl.glTranslatef(0.285f, -0.6f, 0.0f);        
        gl.glRotatef(90f, 1f, 0f, 0f);
        gl.glRotatef(40f, 0f, 1f, 0f);
        glu.gluCylinder(q, 0.15, .15, 0.65, SLICES, STACKS);
        gl.glPopMatrix();
        gl.glPushMatrix();    
        gl.glTranslatef(0.7f, -1.1f, 0.0f); 
        glu.gluSphere(q, 0.148f, SLICES, STACKS);
        gl.glPopMatrix();
        }
    }
        public void draw_piernas(GL gl,GLU glu,char c, boolean left){
        
       if(c== 'C'){
          set_cafe_material(gl);
        gl.glPushMatrix();
        gl.glTranslatef(-0.285f, -1.4f, 0.0f);        
        gl.glRotatef(85f, 1f, 0f, 0f);
        glu.gluCylinder(q, 0.15, .15, 0.65, SLICES, STACKS);
        gl.glPopMatrix();
        // pierna der
        gl.glPushMatrix();
        gl.glTranslatef(0.287f, -1.4f, 0.0f);        
        gl.glRotatef(80f, 1f, 0f, 0f);
        glu.gluCylinder(q, 0.15, .15, 0.65, SLICES, STACKS);
        gl.glPopMatrix();
        
        gl.glPushMatrix();    
        gl.glTranslatef(0.29f, -2.05f, 0.0f); 
        glu.gluSphere(q, 0.15f, SLICES, STACKS);
        gl.glPopMatrix();
        gl.glPushMatrix();    
        gl.glTranslatef(-0.29f, -2.05f, 0.0f); 
        glu.gluSphere(q, 0.15f, SLICES, STACKS);
        gl.glPopMatrix(); 
       }else if(c == 'S'){
           // pierna izq
        set_cafe_material(gl);
        gl.glPushMatrix();
        gl.glTranslatef(-0.285f, -1.4f, 0.0f);        
        gl.glRotatef(90f, 1f, 0f, 0f);
        glu.gluCylinder(q, 0.15, .15, 0.65, SLICES, STACKS);
        gl.glPopMatrix();
        // pierna der
        gl.glPushMatrix();
        gl.glTranslatef(0.287f, -1.4f, 0.0f);        
        gl.glRotatef(90f, 1f, 0f, 0f);
        glu.gluCylinder(q, 0.15, .15, 0.65, SLICES, STACKS);
        gl.glPopMatrix();
        
        gl.glPushMatrix();    
        gl.glTranslatef(0.287f, -2.05f, 0.0f); 
        glu.gluSphere(q, 0.15f, SLICES, STACKS);
        gl.glPopMatrix();
        gl.glPushMatrix();    
        gl.glTranslatef(-0.285f, -2.05f, 0.0f); 
        glu.gluSphere(q, 0.15f, SLICES, STACKS);
        gl.glPopMatrix();
       }else if (c=='P'){
          // pierna izq
        set_cafe_material(gl);
        gl.glPushMatrix();
        gl.glTranslatef(-0.285f, -1.4f, 0.0f);        
        gl.glRotatef(50f, 1f, 0f, 0f);
        glu.gluCylinder(q, 0.15, .15, 0.65, SLICES, STACKS);
        gl.glPopMatrix();
        // pierna der
        gl.glPushMatrix();
        gl.glTranslatef(0.287f, -1.4f, 0.0f);        
        gl.glRotatef(90f, 1f, 0f, 0f);
        glu.gluCylinder(q, 0.15, .15, 0.65, SLICES, STACKS);
        gl.glPopMatrix();
        
        gl.glPushMatrix();    
        gl.glTranslatef(0.287f, -2.05f, 0.0f); 
        glu.gluSphere(q, 0.15f, SLICES, STACKS);
        gl.glPopMatrix();
        gl.glPushMatrix();    
        gl.glTranslatef(-0.285f, -1.95f, 0.47f); 
        glu.gluSphere(q, 0.15f, SLICES, STACKS);
        gl.glPopMatrix();
        
       }
       else{
        // pierna izq
        set_cafe_material(gl);
        gl.glPushMatrix();
        gl.glTranslatef(-0.285f, -1.4f, 0.0f);        
        gl.glRotatef(90f, 1f, 0f, 0f);
        glu.gluCylinder(q, 0.15, .15, 0.65, SLICES, STACKS);
        gl.glPopMatrix();
        // pierna der
        gl.glPushMatrix();
        gl.glTranslatef(0.287f, -1.4f, 0.0f);        
        gl.glRotatef(90f, 1f, 0f, 0f);
        glu.gluCylinder(q, 0.15, .15, 0.65, SLICES, STACKS);
        gl.glPopMatrix();
        
        gl.glPushMatrix();    
        gl.glTranslatef(0.287f, -2.05f, 0.0f); 
        glu.gluSphere(q, 0.15f, SLICES, STACKS);
        gl.glPopMatrix();
        gl.glPushMatrix();    
        gl.glTranslatef(-0.285f, -2.05f, 0.0f); 
        glu.gluSphere(q, 0.15f, SLICES, STACKS);
        gl.glPopMatrix();
       }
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
    
    public void draw_box (GL gl, GLU glu){
         gl.glPushMatrix();
        set_transparent_material(gl, 0.005f);
        //set_red_material(gl);
        box(gl);
        gl.glPopMatrix();
    
    }   
    
    public void set_red_material (GL gl){
        
        float[] mat_ambient ={ 0.8f,0.05f,0.15f,0.2f };
        float[] mat_diffuse ={ 0.4f,0.4f,0.4f,1.0f};
        float[] mat_specular ={0.7f,0.6f,0.6f,1.0f };
        float shine =15.0f ;
        gl.glMaterialfv(GL.GL_FRONT_AND_BACK,GL.GL_AMBIENT,mat_ambient, 0);
        gl.glMaterialfv(GL.GL_FRONT_AND_BACK,GL.GL_DIFFUSE,mat_diffuse,0);
        gl.glMaterialfv(GL.GL_FRONT_AND_BACK,GL.GL_SPECULAR,mat_specular,0);
        gl.glMaterialf(GL.GL_FRONT_AND_BACK,GL.GL_SHININESS,shine); 
    }
    public void set_blanco_material (GL gl){    
        float mat_ambient[]={1.0f,1.0f,1.0f,1.0f};
        float mat_diffuse[]={1.0f,1.0f,1.0f,1.0f};
        float mat_specular[]={0.8f,0.8f,0.8f,1.0f};
        float shine=51.2f;    
                
        gl.glMaterialfv(GL.GL_FRONT_AND_BACK,GL.GL_AMBIENT,mat_ambient, 0);
        gl.glMaterialfv(GL.GL_FRONT_AND_BACK,GL.GL_DIFFUSE,mat_diffuse,0);
        gl.glMaterialfv(GL.GL_FRONT_AND_BACK,GL.GL_SPECULAR,mat_specular,0);
        gl.glMaterialf(GL.GL_FRONT_AND_BACK,GL.GL_SHININESS,shine);
        
    }
    public void set_black_material (GL gl){
        
        float mat_ambient[]={0.0f,0.0f,0.0f,1.0f};//luz ambiente 
        float mat_diffuse[]={0.0f,0.0f,0.0f,1.0f};//luz que absorve y apela
        float mat_specular[]={0.0f,0.0f,0.0f,1.0f};// luz objeto
        float shine=125.2f;    // cuanto brilla
                
        gl.glMaterialfv(GL.GL_FRONT_AND_BACK,GL.GL_AMBIENT,mat_ambient, 0);
        gl.glMaterialfv(GL.GL_FRONT_AND_BACK,GL.GL_DIFFUSE,mat_diffuse,0);
        gl.glMaterialfv(GL.GL_FRONT_AND_BACK,GL.GL_SPECULAR,mat_specular,0);
        gl.glMaterialf(GL.GL_FRONT_AND_BACK,GL.GL_SHININESS,shine);
        
    }
    public void set_rosa_material (GL gl){    
        float mat_ambient[]={1.0f,0.5f,0.5f,1.0f};
        float mat_diffuse[]={1.0f,0.5f,0.5f,1f};
        float mat_specular[]={1.0f,1.0f,1.0f,1f};
        float shine=128f;    
        gl.glMaterialfv(GL.GL_FRONT_AND_BACK,GL.GL_AMBIENT,mat_ambient, 0);
        gl.glMaterialfv(GL.GL_FRONT_AND_BACK,GL.GL_DIFFUSE,mat_diffuse,0);
        gl.glMaterialfv(GL.GL_FRONT_AND_BACK,GL.GL_SPECULAR,mat_specular,0);
        gl.glMaterialf(GL.GL_FRONT_AND_BACK,GL.GL_SHININESS,shine);
        
    }
    public void set_dorado_material (GL gl){    
        float mat_ambient[]={0.8f,0.6f,0.2f,1.0f};
        float mat_diffuse[]={1.0f,0.6f,0.2f,1f};
        float mat_specular[]={1.0f,0.8f,0.2f,1f};
        float shine=128f;    
        gl.glMaterialfv(GL.GL_FRONT_AND_BACK,GL.GL_AMBIENT,mat_ambient, 0);
        gl.glMaterialfv(GL.GL_FRONT_AND_BACK,GL.GL_DIFFUSE,mat_diffuse,0);
        gl.glMaterialfv(GL.GL_FRONT_AND_BACK,GL.GL_SPECULAR,mat_specular,0);
        gl.glMaterialf(GL.GL_FRONT_AND_BACK,GL.GL_SHININESS,shine);
        
    }
    public void set_beige_material (GL gl){    
        float mat_ambient[]={0.76f,0.69f,0.57f,1.0f};
        float mat_diffuse[]={0.76f,0.69f,0.57f,1f};
        float mat_specular[]={1.0f,1.0f,1.0f,1f};
        float shine=128f;    
        gl.glMaterialfv(GL.GL_FRONT_AND_BACK,GL.GL_AMBIENT,mat_ambient, 0);
        gl.glMaterialfv(GL.GL_FRONT_AND_BACK,GL.GL_DIFFUSE,mat_diffuse,0);
        gl.glMaterialfv(GL.GL_FRONT_AND_BACK,GL.GL_SPECULAR,mat_specular,0);
        gl.glMaterialf(GL.GL_FRONT_AND_BACK,GL.GL_SHININESS,shine);
        
    }
    public void set_cafe_material (GL gl){    
        float mat_ambient[]={0.8f,0.45f,0.25f,1.0f};
        float mat_diffuse[]={0.8f,0.45f,0.25f,1f};
        float mat_specular[]={0.4f,0.4f,0.4f,1f};
        float shine=128f;    
        gl.glMaterialfv(GL.GL_FRONT_AND_BACK,GL.GL_AMBIENT,mat_ambient, 0);
        gl.glMaterialfv(GL.GL_FRONT_AND_BACK,GL.GL_DIFFUSE,mat_diffuse,0);
        gl.glMaterialfv(GL.GL_FRONT_AND_BACK,GL.GL_SPECULAR,mat_specular,0);
        gl.glMaterialf(GL.GL_FRONT_AND_BACK,GL.GL_SHININESS,shine);
        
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
