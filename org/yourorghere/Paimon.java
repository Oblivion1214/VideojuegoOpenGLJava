package org.yourorghere;

/**
 *
 * @author Saul Jesus De La Cruz Balbuena
 */

import com.sun.opengl.util.texture.Texture;
import javafx.scene.shape.Sphere;
import javax.media.opengl.GL;
import javax.media.opengl.glu.GLU;
import javax.media.opengl.glu.GLUquadric;

public class Paimon {
    
    //precision and global variables
    private static final int SLICES=40;
    private static final int STACKS=40;
    private GLUquadric q=null;
    private static int mvt=0;
    
    //heigth and widht of each components
    private static final float HEIGHT_NECK=0.1f;
    private static final float TOP_SCARF_NECK = 0.15f;
    private static final float BOTTOM_SCARF_NECK = 0.25f;
    private static final float HEIGHT_SCARF_NECK = 0.1f;
    private static final float HEIGHT_BODY=0.6f;
    private static final float TOP_BODY=0.15f;
    private static final float BOTTOM_BODY=0.32f;
    private static final float TOP_PANTS=0.16f;
    private static final float BOTTOM_PANTS=0.12f;
    private static final float HEIGHT_PANTS=0.060f;
    private static final float HEIGHT_LEGS=0.65f;
    private static final float WIDTH_LEGS=0.055f;
    private static final float HEIGHT_ARMS=0.35f;
    private static final float WIDTH_ARMS=0.09f;
    private static final float WIDTH_HEAD=0.3f;
    private static final float WIDTH_EYES=0.1f;
    private static final float WIDTH_IRIS=0.058f;
    private static final float WIDTH_PUPILS=0.02f;
    private static final float WIDTH_HANDS=0.1f;
    private static final float WIDTH_TACON=0.05f;
    private static final float HEIGHT_TACON=0.05f;
    private static final float WIDTH_OPEN_MOUTH=0.08f;
    private static final float WIDTH_BUTTONS=0.03f;
    private static final float WIDTH_BONNET=0.33f;
    
    
    //position of each component int the window
    public Paimon(){}
    
    public void paimon (GL gl, boolean caminar, boolean saltar, boolean flex_brazos, boolean flex_cuerpo, boolean flex_piernas, boolean llorando, boolean morida){
        
        GLU glu = new GLU();
        q=glu.gluNewQuadric();
        glu.gluQuadricDrawStyle(q, GLU.GLU_FILL);
        glu.gluQuadricOrientation(q, GLU.GLU_OUTSIDE);
        glu.gluQuadricNormals(q, GLU.GLU_SMOOTH);
        
        
        //Paimon is walking
        if(caminar && mvt%20+10>20){
            draw_legs(gl, glu, 'Q', false);
            draw_legs(gl, glu, ' ', true);
            draw_arm_left(gl, glu, ' ');
            draw_arm_right(gl, glu, 'Q');
            draw_body (gl, glu,' ');
            draw_head (gl, glu, false, false, false);
        }
        else if(caminar && mvt%20+10<=20){
            draw_legs(gl, glu, ' ', false);
            draw_legs(gl, glu, 'Q', true);
            draw_arm_left(gl, glu, 'Q');
            draw_arm_right(gl, glu, ' ');
            draw_body (gl, glu,' ');
            draw_head (gl, glu, false, false, false);
        }
           
        
        //Paimon is jumping
        else if(saltar && mvt%20+10>20){
            gl.glTranslatef(0f, 0.35f, 0f);
            draw_legs(gl, glu, 'W', false);
            draw_legs(gl, glu, 'W', true);
            draw_arm_left(gl, glu, 'W');
            draw_arm_right(gl, glu, 'W');
            draw_body (gl, glu,' ');
            draw_head (gl, glu, true, false, false);
        }
        
        
        //Paimon is angry
        else if(flex_brazos && mvt%20+10>20){
            draw_legs(gl, glu, ' ', false);
            draw_legs(gl, glu, ' ', true);
            draw_arm_left(gl, glu, 'E');
            draw_arm_right(gl, glu, 'E');
            draw_body (gl, glu,' ');
            draw_head (gl, glu, false, true, false);
        }
        else if(flex_brazos && mvt%20+10<=20){
            draw_legs(gl, glu, ' ', false);
            draw_legs(gl, glu, ' ', true);
            draw_arm_left(gl, glu, 'E');
            draw_arm_right(gl, glu, 'E');
            draw_body (gl, glu,' ');
            draw_head (gl, glu, false, true, false);
        }
        
        
        //Paimon is ehe
        else if(flex_cuerpo && mvt%20+10>20){
            draw_legs(gl, glu, 'A', false);
            draw_legs(gl, glu, 'A', true);
            draw_arm_left(gl, glu, 'A');
            draw_arm_right(gl, glu, 'A');
            draw_body (gl, glu,' ');
            draw_head (gl, glu, false, true, false);
        }
        
        
        //Paimon is tired
        else if(flex_piernas && mvt%20+10>20){
            draw_legs(gl, glu, 'S', false);
            draw_legs(gl, glu, 'S', true);
            draw_arm_left(gl, glu, 'S');
            draw_arm_right(gl, glu, 'S');
            draw_body (gl, glu,'S');
            draw_head (gl, glu, false, true, true);
        }
        else if(flex_piernas && mvt%20+10<=20){
            draw_legs(gl, glu, 'S', true);
            draw_legs(gl, glu, 'S', false);
            draw_arm_left(gl, glu, 'S');
            draw_arm_right(gl, glu, 'S');
            draw_body (gl, glu,'S');
            draw_head (gl, glu, false, true, true);
        }    
        
        //Paimon is crying
        else if(llorando && mvt%20+10>20){
            draw_legs(gl, glu, 'D', false);
            draw_legs(gl, glu, 'D', true);
            draw_arm_left(gl, glu, 'D');
            draw_arm_right(gl, glu, 'D');
            draw_body (gl, glu,'D');
            draw_head (gl, glu, false, false, false);
        }
        else if(llorando && mvt%20+10<=20){
            draw_legs(gl, glu, 'D', true);
            draw_legs(gl, glu, 'D', false);
            draw_arm_left(gl, glu, 'D');
            draw_arm_right(gl, glu, 'D');
            draw_body (gl, glu,'D');
            draw_head (gl, glu, false, false, false);
        }
        
        //Paimon is dead
        else if(morida && mvt%20+10>20){
            gl.glTranslatef(0.0f, -1.4f, -1.5f);
            gl.glRotatef(-90, 1.0f, 0.0f, 0.0f);
            draw_legs(gl, glu, 'F', false);
            draw_legs(gl, glu, 'F', true);
            draw_arm_left(gl, glu, 'F');
            draw_arm_right(gl, glu, 'F');
            draw_body (gl, glu,'F');
            draw_head (gl, glu, false, false, true);
        }
        else if(morida && mvt%20+10<=20){
            gl.glTranslatef(0.0f, -1.4f, -1.5f);
            gl.glRotatef(-90, 1.0f, 0.0f, 0.0f);
            draw_legs(gl, glu, 'F', true);
            draw_legs(gl, glu, 'F', false);
            draw_arm_left(gl, glu, 'F');
            draw_arm_right(gl, glu, 'F');
            draw_body (gl, glu,'F');
            draw_head (gl, glu, false, false, true);
        }
        
        //Paimon is normal
        else{
            draw_legs(gl, glu, ' ', false);
            draw_legs(gl, glu, ' ', true);
            draw_arm_left(gl, glu, ' ');
            draw_arm_right(gl, glu, ' ');
            draw_body (gl, glu,' ');
            draw_head (gl, glu, false, false, false);
        }   
        
        
        
        mvt++;
        draw_hair (gl, glu);
    }
    
    
    public void draw_body (GL gl, GLU glu, char c){
          
        gl.glPushMatrix();
        gl.glTranslatef(0.0f, 0f, 0f);        
        if (c=='A'){
            gl.glRotatef(30, 1.0f, 0.0f, 0.0f);
        }
        //we create paimon neck
        
        gl.glPushMatrix();  
        set_skin_material(gl);
        gl.glRotatef(90f, 1f, 0f, 0f);
        gl.glTranslatef(0.0f, 0.0f, -0.1f);
        glu.gluCylinder(q, 0.1f, 0.1f, HEIGHT_NECK, SLICES, STACKS);
        gl.glRotatef(90f, -1f, 0f, 0f);
        gl.glTranslatef(0.0f, 0.0f, 0f);
        gl.glRotatef(90f, 1f, 0f, 0f);
        glu.gluDisk(q, 0f, 0.1f, SLICES, STACKS);
        gl.glPopMatrix();
        
        //we create paimon scarf 1
        
        gl.glPushMatrix(); 
        set_blue_marine_material(gl);
        gl.glRotatef(90f, 1f, 0f, 0f);
        gl.glTranslatef(0.0f, 0.0f, -0.005f);
        glu.gluCylinder(q, TOP_SCARF_NECK, BOTTOM_SCARF_NECK, HEIGHT_SCARF_NECK, SLICES, STACKS);
        gl.glRotatef(90f, -1f, 0f, 0f);
        gl.glTranslatef(0.0f, -0.005f, 0f);
        gl.glRotatef(90f, 1f, 0f, 0f);
        glu.gluDisk(q, 0f, TOP_BODY, SLICES, STACKS);
        gl.glPopMatrix();
                 
        //we create paimon scarf 2
       
        gl.glPushMatrix();  
         set_white_material(gl);
        gl.glRotatef(90f, 1f, 0f, 0f);
        gl.glTranslatef(0.0f, 0.0f, 0.009f);
        glu.gluCylinder(q, 0.15f, 0.25f, 0.18, SLICES, STACKS);
        gl.glPopMatrix();
        set_grey_material(gl);
        gl.glPushMatrix();       
        gl.glRotatef(90f, 1f, 0f, 0f);
        gl.glTranslatef(0.0f, 0.0f, 0.12f);
        glu.gluCylinder(q, 0.20f, 0.265f, 0.08, SLICES, STACKS);
        gl.glPopMatrix();
        
        //we create paimon body
        
        gl.glPushMatrix();
        set_white_material(gl);
        gl.glRotatef(90f, 1f, 0f, 0f);
        glu.gluCylinder(q, TOP_BODY, BOTTOM_BODY, HEIGHT_BODY, SLICES, STACKS);
        gl.glRotatef(90f, -1f, 0f, 0f);
        gl.glTranslatef(0.0f, -HEIGHT_BODY, 0f);
        gl.glRotatef(90f, 1f, 0f, 0f);
        glu.gluDisk(q, 0f, BOTTOM_BODY, SLICES, STACKS);
        gl.glPopMatrix();
        
        //we create pants
        
        gl.glPushMatrix();  
        set_hair_material(gl);
        gl.glRotatef(90f, 1f, 0f, 0f);
        gl.glTranslatef(-0.15f, 0.0f, 0.69f);
        glu.gluCylinder(q, TOP_PANTS, BOTTOM_PANTS, HEIGHT_PANTS, SLICES, STACKS);
        gl.glRotatef(90f, -1f, 0f, 0f);
        gl.glTranslatef(0.0f, -HEIGHT_PANTS, 0.0f);
        gl.glRotatef(90f, 1f, 0f, 0f);
        glu.gluDisk(q, 0f, BOTTOM_PANTS, SLICES, STACKS);
        gl.glPopMatrix();
        
        
        gl.glPushMatrix();    
        set_hair_material(gl);
        gl.glRotatef(90f, 1f, 0f, 0f);
        gl.glTranslatef(0.15f, 0.0f, 0.69f);
        glu.gluCylinder(q, TOP_PANTS, BOTTOM_PANTS, HEIGHT_PANTS, SLICES, STACKS);
        gl.glRotatef(90f, -1f, 0f, 0f);
        gl.glTranslatef(0.0f, -HEIGHT_PANTS, 0.0f);
        gl.glRotatef(90f, 1f, 0f, 0f);
        glu.gluDisk(q, 0f, BOTTOM_PANTS, SLICES, STACKS);
        gl.glPopMatrix();
        
        //we create sweat buttons
        gl.glPushMatrix();
        set_perl_material(gl);
        gl.glTranslatef(0.0f, -0.3f, 0.22f);        
        glu.gluSphere(q, WIDTH_BUTTONS, SLICES, STACKS);
        gl.glPopMatrix();
        
        
        gl.glPushMatrix();
        set_white_material(gl);
        gl.glTranslatef(0.0f, -0.6f, 0.0f);
        gl.glRotatef(93f, 1f, 0f, 0f);
        draw_torus(gl, 0.26f, 0.095f, SLICES, STACKS);
        gl.glPopMatrix();
        
        gl.glPopMatrix();
        
    }
     
    public void draw_hair (GL gl, GLU glu){
        gl.glPushMatrix();
        //we create base hair    
        gl.glPushMatrix();
        set_hair_material(gl);
        gl.glTranslatef(0.0f, 0.37f, 0.0f);
        gl.glRotatef(350f, 1f, 0f, 0f);
        double[] cutplane=new double[]{0.0f,1.0f,-0.9f,0.0f};
        gl.glClipPlane(GL.GL_CLIP_PLANE2,cutplane,0);
        gl.glEnable(GL.GL_CLIP_PLANE2);
        glu.gluSphere(q, WIDTH_BONNET, 10, 10);    
        gl.glDisable(GL.GL_CLIP_PLANE2);
        gl.glPopMatrix();
         
//        //we create lock left back 1
//        gl.glPushMatrix();
//        set_hair_material(gl);
//        gl.glTranslatef(0.1f, 0.28f, -0.2f);     
//        gl.glRotatef(90f, 1f, 0f, 0f);
//        gl.glRotatef(90f, 0f, 0f, 1f);
//        for (int i = 0; i < 30; i++) {
//            gl.glTranslatef(0.0f, -0.00f, -0.005f); // Disminuir y y z
//            gl.glRotatef(1f, 1f, 0f, 0f);
//            glu.gluCylinder(q, 0.07f, 0.0f, HEIGHT_PANTS + 0.25, SLICES, SLICES);
//        }
//        gl.glPopMatrix();
//        
//        //we create lock left back 2
//        gl.glPushMatrix();
//        set_hair_material(gl);
//        gl.glTranslatef(0.00f, 0.2f, -0.2f);     
//        gl.glRotatef(90f, 1f, 0f, 0f);
//        gl.glRotatef(90f, 0f, 0f, 1f);
//        for (int i = 0; i < 30; i++) {
//            gl.glTranslatef(0.0f, -0.00f, -0.005f); // Disminuir y y z
//            gl.glRotatef(1f, 1f, 0f, 0f);
//            glu.gluCylinder(q, 0.07f, 0.0f, HEIGHT_PANTS + 0.18, SLICES, SLICES);
//        }
//        gl.glPopMatrix();
//        
//        //we create lock right back 1
//        gl.glPushMatrix();
//        set_hair_material(gl);
//        gl.glTranslatef(-0.1f, 0.28f, -0.2f);   
//        gl.glRotatef(90f, 1f, 0f, 0f);
//        gl.glRotatef(-90f, 0f, 0f, 1f);
//        for (int i = 0; i < 30; i++) {
//            gl.glTranslatef(0.0f, -0.00f, -0.005f); // Disminuir y y z
//            gl.glRotatef(1f, 1f, 0f, 0f);
//            glu.gluCylinder(q, 0.07f, 0.0f, HEIGHT_PANTS + 0.25, SLICES, SLICES);
//        }
//        gl.glPopMatrix();
//        
//        //we create lock right back 2
//        gl.glPushMatrix();
//        set_hair_material(gl);
//        gl.glTranslatef(0.00f, 0.2f, -0.2f);     
//        gl.glRotatef(90f, 1f, 0f, 0f);
//        gl.glRotatef(-90f, 0f, 0f, 1f);
//        for (int i = 0; i < 30; i++) {
//            gl.glTranslatef(0.0f, -0.00f, -0.005f); // Disminuir y y z
//            gl.glRotatef(1f, 1f, 0f, 0f);
//            glu.gluCylinder(q, 0.07f, 0.0f, HEIGHT_PANTS + 0.18, SLICES, SLICES);
//        }
//        gl.glPopMatrix();
//                
//        //we create hair left 1
//        gl.glPushMatrix();
//        set_hair_material(gl);
//        gl.glTranslatef(-0.265f, 0.28f, 0.265f);    
//        gl.glRotatef(42f, 1f, 0f, 0f);
//        gl.glRotatef(-9f, 0f, 1f, 0f);
//        gl.glRotatef(0f, 0f, 0f, 1f);
//        for (int i = 0; i < 30; i++) {
//            gl.glTranslatef(0.0f, -0.00f, -0.01f); // Disminuir y y z
//            gl.glRotatef(1f, 1f, 0f, 0f);
//            glu.gluCylinder(q, 0.03f, 0.001f, HEIGHT_PANTS + 0.02, SLICES, SLICES);
//        }
//        gl.glPopMatrix();
//        
//        //we create hair left 2
//        gl.glPushMatrix();
//        set_hair_material(gl);
//        gl.glTranslatef(-0.265f, 0.25f, 0.215f);   
//        gl.glRotatef(48f, 1f, 0f, 0f);
//        gl.glRotatef(-5f, 0f, 1f, 0f);
//        gl.glRotatef(0f, 0f, 0f, 1f);
//        for (int i = 0; i < 30; i++) {
//            gl.glTranslatef(0.0f, -0.00f, -0.01f); // Disminuir y y z
//            gl.glRotatef(1f, 1f, 0f, 0f);
//            glu.gluCylinder(q, 0.032f, 0.001f, HEIGHT_PANTS + 0.06, SLICES, SLICES);
//        }
//        gl.glPopMatrix();
//        
//        //we create hair left 3
//        gl.glPushMatrix();
//        set_hair_material(gl);
//        gl.glTranslatef(-0.275f, 0.22f, 0.18f);   
//        gl.glRotatef(90f, 1f, 0f, 0f);
//        gl.glRotatef(-4f, 0f, 1f, 0f);
//        gl.glRotatef(-40f, 1f, 0f, 0f);
//        for (int i = 0; i < 30; i++) {
//            gl.glTranslatef(0.0f, -0.00f, -0.01f); // Disminuir y y z
//            gl.glRotatef(1f, 1f, 0f, 0f);
//            glu.gluCylinder(q, 0.04f, 0.001f, HEIGHT_PANTS + 0.15, SLICES, SLICES);
//        }
//        gl.glPopMatrix();
//        
//        //we create hair left 4
//        gl.glPushMatrix();
//        set_hair_material(gl);
//        gl.glTranslatef(-0.275f, 0.22f, 0.14f);    
//        gl.glRotatef(90f, 1f, 0f, 0f);
//        gl.glRotatef(-4f, 0f, 1f, 0f);
//        gl.glRotatef(-40f, 1f, 0f, 0f);
//        for (int i = 0; i < 30; i++) {
//            gl.glTranslatef(0.0f, -0.00f, -0.01f); // Disminuir y y z
//            gl.glRotatef(1f, 1f, 0f, 0f);
//            glu.gluCylinder(q, 0.04f, 0.001f, HEIGHT_PANTS + 0.23, SLICES, SLICES);
//        }
//        gl.glPopMatrix();
//        
//        //we create hair left 5
//        gl.glPushMatrix();
//        set_hair_material(gl);
//        gl.glTranslatef(-0.28f, 0.12f, 0.08f);   
//        gl.glRotatef(99f, 1f, 0f, 0f);
//        gl.glRotatef(-0.8f, 0f, 1f, 0f);
//        gl.glRotatef(-40f, 1f, 0f, 0f);
//        for (int i = 0; i < 30; i++) {
//            gl.glTranslatef(0.0f, -0.00f, -0.01f); // Disminuir y y z
//            gl.glRotatef(1f, 1f, 0f, 0f);
//            glu.gluCylinder(q, 0.032f, 0.001f, HEIGHT_PANTS + 0.04, SLICES, SLICES);
//        }
//        gl.glPopMatrix();
//        
//        //we create hair left 6
//        gl.glPushMatrix();
//        set_hair_material(gl);
//        gl.glTranslatef(-0.287f, 0.1f, 0.045f);   
//        gl.glRotatef(95f, 1f, 0f, 0f);
//        gl.glRotatef(-3f, 0f, 1f, 0f);
//        gl.glRotatef(-40f, 1f, 0f, 0f);
//        for (int i = 0; i < 25; i++) {
//            gl.glTranslatef(0.0f, -0.00f, -0.01f); // Disminuir y y z
//            gl.glRotatef(1f, 1f, 0f, 0f);
//            glu.gluCylinder(q, 0.028f, 0.001f, HEIGHT_PANTS + 0.03f , SLICES, SLICES);
//        }
//        gl.glPopMatrix();
//        
//        //we create hair left 7
//        gl.glPushMatrix();
//        set_hair_material(gl);
//        gl.glTranslatef(-0.26f, 0.145f, -0.04f);   
//        gl.glRotatef(100f, 1f, 0f, 0f);
//        gl.glRotatef(-2f, 0f, 1f, 0f);
//        gl.glRotatef(-40f, 1f, 0f, 0f);
//        for (int i = 0; i < 15; i++) {
//            gl.glTranslatef(0.0f, -0.00f, -0.01f); // Disminuir y y z
//            gl.glRotatef(1f, 1f, 0f, 0f);
//            glu.gluCylinder(q, 0.028f, 0.001f, HEIGHT_PANTS + 0.03f , SLICES, SLICES);
//        }
//        gl.glPopMatrix();
//        
//        //we create hair left 8
//        gl.glPushMatrix();
//        set_hair_material(gl);
//        gl.glTranslatef(-0.235f, 0.13f, -0.08f);   
//        gl.glRotatef(100f, 1f, 0f, 0f);
//        gl.glRotatef(-2f, 0f, 1f, 0f);
//        gl.glRotatef(-40f, 1f, 0f, 0f);
//        for (int i = 0; i < 10; i++) {
//            gl.glTranslatef(0.0f, -0.00f, -0.01f); // Disminuir y y z
//            gl.glRotatef(1f, 1f, 0f, 0f);
//            glu.gluCylinder(q, 0.028f, 0.001f, HEIGHT_PANTS + 0.03f , SLICES, SLICES);
//        }
//        gl.glPopMatrix();
//        
//        //we create hair left 9
//        gl.glPushMatrix();
//        set_hair_material(gl);
//        gl.glTranslatef(-0.215f, 0.125f, -0.135f);   
//        gl.glRotatef(100f, 1f, 0f, 0f);
//        gl.glRotatef(-2f, 0f, 1f, 0f);
//        gl.glRotatef(-40f, 1f, 0f, 0f);
//        for (int i = 0; i < 7; i++) {
//            gl.glTranslatef(0.0f, -0.00f, -0.01f); // Disminuir y y z
//            gl.glRotatef(1f, 1f, 0f, 0f);
//            glu.gluCylinder(q, 0.028f, 0.001f, HEIGHT_PANTS + 0.03f , SLICES, SLICES);
//        }
//        gl.glPopMatrix();
//        
//        //we create hair right 1
//        gl.glPushMatrix();
//        set_hair_material(gl);
//        gl.glTranslatef(0.265f, 0.28f, 0.265f);    
//        gl.glRotatef(42f, 1f, 0f, 0f);
//        gl.glRotatef(9f, 0f, 1f, 0f);
//        gl.glRotatef(0f, 0f, 0f, 1f);
//        for (int i = 0; i < 30; i++) {
//            gl.glTranslatef(0.0f, -0.00f, -0.01f); // Disminuir y y z
//            gl.glRotatef(1f, 1f, 0f, 0f);
//            glu.gluCylinder(q, 0.03f, 0.001f, HEIGHT_PANTS + 0.02f, SLICES, SLICES);
//        }
//        gl.glPopMatrix();
//        
//        //we create hair right 2
//        gl.glPushMatrix();
//        set_hair_material(gl);
//        gl.glTranslatef(0.265f, 0.25f, 0.215f);   
//        gl.glRotatef(48f, 1f, 0f, 0f);
//        gl.glRotatef(5f, 0f, 1f, 0f);
//        gl.glRotatef(0f, 0f, 0f, 1f);
//        for (int i = 0; i < 30; i++) {
//            gl.glTranslatef(0.0f, -0.00f, -0.01f); // Disminuir y y z
//            gl.glRotatef(1f, 1f, 0f, 0f);
//            glu.gluCylinder(q, 0.032f, 0.001f, HEIGHT_PANTS + 0.06, SLICES, SLICES);
//        }
//        gl.glPopMatrix();
//        
//        //we create hair right 3
//        gl.glPushMatrix();
//        set_hair_material(gl);
//        gl.glTranslatef(0.275f, 0.22f, 0.18f);  
//        gl.glRotatef(90f, 1f, 0f, 0f);
//        gl.glRotatef(4f, 0f, 1f, 0f);
//        gl.glRotatef(-40f, 1f, 0f, 0f);
//        for (int i = 0; i < 30; i++) {
//            gl.glTranslatef(0.0f, -0.00f, -0.01f); // Disminuir y y z
//            gl.glRotatef(1f, 1f, 0f, 0f);
//            glu.gluCylinder(q, 0.04f, 0.001f, HEIGHT_PANTS + 0.15, SLICES, SLICES);
//        }
//        gl.glPopMatrix();
//        
//        //we create hair right 4
//        gl.glPushMatrix();
//        set_hair_material(gl);
//        gl.glTranslatef(0.275f, 0.22f, 0.14f);  
//        gl.glRotatef(90f, 1f, 0f, 0f);
//        gl.glRotatef(4f, 0f, 1f, 0f);
//        gl.glRotatef(-40f, 1f, 0f, 0f);
//        for (int i = 0; i < 30; i++) {
//            gl.glTranslatef(0.0f, -0.00f, -0.01f); // Disminuir y y z
//            gl.glRotatef(1f, 1f, 0f, 0f);
//            glu.gluCylinder(q, 0.04f, 0.001f, HEIGHT_PANTS + 0.23, SLICES, SLICES);
//        }
//        gl.glPopMatrix();
//        
//        //we create hair right 5
//        gl.glPushMatrix();
//        set_hair_material(gl);
//        gl.glTranslatef(0.28f, 0.12f, 0.08f);   
//        gl.glRotatef(99f, 1f, 0f, 0f);
//        gl.glRotatef(0.8f, 0f, 1f, 0f);
//        gl.glRotatef(-40f, 1f, 0f, 0f);
//        for (int i = 0; i < 30; i++) {
//            gl.glTranslatef(0.0f, -0.00f, -0.01f); // Disminuir y y z
//            gl.glRotatef(1f, 1f, 0f, 0f);
//            glu.gluCylinder(q, 0.032f, 0.001f, HEIGHT_PANTS + 0.04, SLICES, SLICES);
//        }
//        gl.glPopMatrix();
//        
//        //we create hair right 6
//        gl.glPushMatrix();
//        set_hair_material(gl);
//        gl.glTranslatef(0.287f, 0.1f, 0.045f);   
//        gl.glRotatef(95f, 1f, 0f, 0f);
//        gl.glRotatef(3f, 0f, 1f, 0f);
//        gl.glRotatef(-40f, 1f, 0f, 0f);
//        for (int i = 0; i < 25; i++) {
//            gl.glTranslatef(0.0f, -0.00f, -0.01f); // Disminuir y y z
//            gl.glRotatef(1f, 1f, 0f, 0f);
//            glu.gluCylinder(q, 0.028f, 0.001f, HEIGHT_PANTS + 0.03f , SLICES, SLICES);
//        }
//        gl.glPopMatrix();
//        
//        //we create hair right 7
//        gl.glPushMatrix();
//        set_hair_material(gl);
//        gl.glTranslatef(0.26f, 0.145f, -0.04f);   
//        gl.glRotatef(100f, 1f, 0f, 0f);
//        gl.glRotatef(-2f, 0f, 1f, 0f);
//        gl.glRotatef(-40f, 1f, 0f, 0f);
//        for (int i = 0; i < 15; i++) {
//            gl.glTranslatef(0.0f, -0.00f, -0.01f); // Disminuir y y z
//            gl.glRotatef(1f, 1f, 0f, 0f);
//            glu.gluCylinder(q, 0.028f, 0.001f, HEIGHT_PANTS + 0.03f , SLICES, SLICES);
//        }
//        gl.glPopMatrix();
//        
//        //we create hair right 8
//        gl.glPushMatrix();
//        set_hair_material(gl);
//        gl.glTranslatef(0.235f, 0.13f, -0.08f);   
//        gl.glRotatef(100f, 1f, 0f, 0f);
//        gl.glRotatef(-2f, 0f, 1f, 0f);
//        gl.glRotatef(-40f, 1f, 0f, 0f);
//        for (int i = 0; i < 10; i++) {
//            gl.glTranslatef(0.0f, -0.00f, -0.01f); // Disminuir y y z
//            gl.glRotatef(1f, 1f, 0f, 0f);
//            glu.gluCylinder(q, 0.028f, 0.001f, HEIGHT_PANTS + 0.03f , SLICES, SLICES);
//        }
//        gl.glPopMatrix();
//        
//        //we create hair right 9
//        gl.glPushMatrix();
//        set_hair_material(gl);
//        gl.glTranslatef(0.215f, 0.125f, -0.135f);   
//        gl.glRotatef(100f, 1f, 0f, 0f);
//        gl.glRotatef(-2f, 0f, 1f, 0f);
//        gl.glRotatef(-40f, 1f, 0f, 0f);
//        for (int i = 0; i < 7; i++) {
//            gl.glTranslatef(0.0f, -0.00f, -0.01f); // Disminuir y y z
//            gl.glRotatef(1f, 1f, 0f, 0f);
//            glu.gluCylinder(q, 0.028f, 0.001f, HEIGHT_PANTS + 0.03f , SLICES, SLICES);
//        }
//        gl.glPopMatrix();
//        
//        //we create left high
//        gl.glPushMatrix();
//        set_hair_material(gl);
//        gl.glTranslatef(-0.31f, 0.45f, -0.07f);   
//        gl.glRotatef(-90f, 1f, 0f, 0f);
//        gl.glRotatef(-100f, 0f, 1f, 0f);
//        gl.glRotatef(-70f, 0f, 0f, 1f);
//        for (int i = 0; i < 50; i++) {
//            gl.glTranslatef(0.0f, 0.00f, -0.002f); // Disminuir y y z
//            gl.glRotatef(1f, 1f, 0f, 0f);
//            glu.gluCylinder(q, 0.03f, 0.0f, HEIGHT_PANTS + 0.06, SLICES, SLICES);
//        }
//        gl.glPopMatrix();
//        
//        //we create Right high 1
//        gl.glPushMatrix();
//        set_hair_material(gl);
//        gl.glTranslatef(0.31f, 0.42f, -0.07f);   
//        gl.glRotatef(90f, 1f, 0f, 0f);
//        gl.glRotatef(100f, 0f, 1f, 0f);
//        gl.glRotatef(-60f, 0f, 0f, 1f);
//        for (int i = 0; i < 50; i++) {
//            gl.glTranslatef(0.0f, 0.00f, -0.002f); // Disminuir y y z
//            gl.glRotatef(1f, 1f, 0f, 0f);
//            glu.gluCylinder(q, 0.03f, 0.0f, HEIGHT_PANTS + 0.06, SLICES, SLICES);
//        }
//        gl.glPopMatrix();
//        
//        //we create Right high 2
//        gl.glPushMatrix();
//        set_hair_material(gl);
//        gl.glTranslatef(0.31f, 0.5f, -0.07f);   
//        gl.glRotatef(90f, 1f, 0f, 0f);
//        gl.glRotatef(100f, 0f, 1f, 0f);
//        gl.glRotatef(-60f, 0f, 0f, 1f);
//        for (int i = 0; i < 50; i++) {
//            gl.glTranslatef(0.0f, 0.00f, -0.002f); // Disminuir y y z
//            gl.glRotatef(1f, 1f, 0f, 0f);
//            glu.gluCylinder(q, 0.03f, 0.0f, HEIGHT_PANTS + 0.06, SLICES, SLICES);
//        }
//        gl.glPopMatrix();     
//        
//        //we create lock front 1
//        gl.glPushMatrix();
//        set_hair_material(gl);
//        gl.glTranslatef(-0.075f, 0.535f, 0.24f);   
//        gl.glRotatef(30f, 1f, 0f, 0f);
//        gl.glRotatef(40f, 0f, 1f, 0f);
//        gl.glRotatef(-70f, 0f, 0f, 1f);
//        for (int i = 0; i < 50; i++) {
//            gl.glTranslatef(0.0f, 0.00f, -0.002f); // Disminuir y y z
//            gl.glRotatef(1f, 1f, 0f, 0f);
//            glu.gluCylinder(q, 0.03f, 0.0f, HEIGHT_PANTS + 0.05, SLICES, SLICES);
//        }
//        gl.glPopMatrix();
//        
//        //we create lock front 2
//        gl.glPushMatrix();
//        set_hair_material(gl);
//        gl.glTranslatef(-0.04f, 0.54f, 0.245f);   
//        gl.glRotatef(30f, 1f, 0f, 0f);
//        gl.glRotatef(40f, 0f, 1f, 0f);
//        gl.glRotatef(-70f, 0f, 0f, 1f);
//        for (int i = 0; i < 50; i++) {
//            gl.glTranslatef(0.0f, 0.00f, -0.002f); // Disminuir y y z
//            gl.glRotatef(1f, 1f, 0f, 0f);
//            glu.gluCylinder(q, 0.03f, 0.0f, HEIGHT_PANTS + 0.05, SLICES, SLICES);
//        }
//        gl.glPopMatrix();
//        
//        //we create lock front 3
//        gl.glPushMatrix();
//        set_hair_material(gl);
//        gl.glTranslatef(0.005f, 0.54f, 0.245f);   
//        gl.glRotatef(30f, 1f, 0f, 0f);
//        gl.glRotatef(40f, 0f, 1f, 0f);
//        gl.glRotatef(-70f, 0f, 0f, 1f);
//        for (int i = 0; i < 50; i++) {
//            gl.glTranslatef(0.0f, 0.00f, -0.002f); // Disminuir y y z
//            gl.glRotatef(1f, 1f, 0f, 0f);
//            glu.gluCylinder(q, 0.03f, 0.0f, HEIGHT_PANTS + 0.05, SLICES, SLICES);
//        }
//        gl.glPopMatrix();
//        
//        //we create lock front 4
//        gl.glPushMatrix();
//        set_hair_material(gl);
//        gl.glTranslatef(0.04f, 0.54f, 0.245f);   
//        gl.glRotatef(30f, 1f, 0f, 0f);
//        gl.glRotatef(40f, 0f, 1f, 0f);
//        gl.glRotatef(-70f, 0f, 0f, 1f);
//        for (int i = 0; i < 50; i++) {
//            gl.glTranslatef(0.0f, 0.00f, -0.002f); // Disminuir y y z
//            gl.glRotatef(1f, 1f, 0f, 0f);
//            glu.gluCylinder(q, 0.03f, 0.0f, HEIGHT_PANTS + 0.05, SLICES, SLICES);
//        }
        gl.glPopMatrix();
        
        //we create lock front left 1
        gl.glPushMatrix();
        set_hair_material(gl);
        gl.glTranslatef(-0.13f, 0.56f, 0.18f);   
        gl.glRotatef(52f, 1f, 0f, 0f);
        gl.glRotatef(-25f, 0f, 1f, 0f);
        gl.glRotatef(-240f, 0f, 0f, 1f);
        for (int i = 0; i < 25; i++) {
            gl.glTranslatef(0.0f, 0.00f, -0.002f); // Disminuir y y z
            gl.glRotatef(1f, 1f, 0f, 0f);
            glu.gluCylinder(q, 0.03f, 0.0f, HEIGHT_PANTS + 0.05, SLICES, SLICES);
        }
        gl.glPopMatrix();
        
        //we create lock front left 2
        gl.glPushMatrix();
        set_hair_material(gl);
        gl.glTranslatef(-0.16f, 0.55f, 0.17f);   
        gl.glRotatef(52f, 1f, 0f, 0f);
        gl.glRotatef(-25f, 0f, 1f, 0f);
        gl.glRotatef(-240f, 0f, 0f, 1f);
        for (int i = 0; i < 25; i++) {
            gl.glTranslatef(0.0f, 0.00f, -0.002f); // Disminuir y y z
            gl.glRotatef(1f, 1f, 0f, 0f);
            glu.gluCylinder(q, 0.03f, 0.0f, HEIGHT_PANTS + 0.05, SLICES, SLICES);
        }
        gl.glPopMatrix();
        
        //we create lock front left 3
        gl.glPushMatrix();
        set_hair_material(gl);
        gl.glTranslatef(-0.19f, 0.53f, 0.15f);   
        gl.glRotatef(52f, 1f, 0f, 0f);
        gl.glRotatef(-25f, 0f, 1f, 0f);
        gl.glRotatef(-240f, 0f, 0f, 1f);
        for (int i = 0; i < 25; i++) {
            gl.glTranslatef(0.0f, 0.00f, -0.002f); // Disminuir y y z
            gl.glRotatef(1f, 1f, 0f, 0f);
            glu.gluCylinder(q, 0.03f, 0.0f, HEIGHT_PANTS + 0.05, SLICES, SLICES);
        }
        gl.glPopMatrix();
        
        //we create lock front left 4
        gl.glPushMatrix();
        set_hair_material(gl);
        gl.glTranslatef(-0.21f, 0.51f, 0.134f);   
        gl.glRotatef(52f, 1f, 0f, 0f);
        gl.glRotatef(-25f, 0f, 1f, 0f);
        gl.glRotatef(-240f, 0f, 0f, 1f);
        for (int i = 0; i < 25; i++) {
            gl.glTranslatef(0.0f, 0.00f, -0.002f); // Disminuir y y z
            gl.glRotatef(1f, 1f, 0f, 0f);
            glu.gluCylinder(q, 0.03f, 0.0f, HEIGHT_PANTS + 0.05, SLICES, SLICES);
        }
        gl.glPopMatrix();
        
        //we create lock front right 1
        gl.glPushMatrix();
        set_hair_material(gl);
        gl.glTranslatef(0.06f, 0.58f, 0.19f);   
        gl.glRotatef(40f, 1f, 0f, 0f);
        gl.glRotatef(25f, 0f, 1f, 0f);
        gl.glRotatef(-90f, 0f, 0f, 1f);
        for (int i = 0; i < 10; i++) {
            gl.glTranslatef(0.0f, 0.00f, -0.002f); // Disminuir y y z
            gl.glRotatef(1f, 1f, 0f, 0f);
            glu.gluCylinder(q, 0.03f, 0.0f, HEIGHT_PANTS + 0.05, SLICES, SLICES);
        }
        gl.glPopMatrix();
        
        //we create lock front right 2
        gl.glPushMatrix();
        set_hair_material(gl);
        gl.glTranslatef(0.1f, 0.58f, 0.18f);   
        gl.glRotatef(40f, 1f, 0f, 0f);
        gl.glRotatef(25f, 0f, 1f, 0f);
        gl.glRotatef(-90f, 0f, 0f, 1f);
        for (int i = 0; i < 10; i++) {
            gl.glTranslatef(0.0f, 0.00f, -0.002f); // Disminuir y y z
            gl.glRotatef(1f, 1f, 0f, 0f);
            glu.gluCylinder(q, 0.03f, 0.0f, HEIGHT_PANTS + 0.05, SLICES, SLICES);
        }
        gl.glPopMatrix();
        
        //we create lock front right 3
        gl.glPushMatrix();
        set_hair_material(gl);
        gl.glTranslatef(0.14f, 0.57f, 0.17f);   
        gl.glRotatef(40f, 1f, 0f, 0f);
        gl.glRotatef(25f, 0f, 1f, 0f);
        gl.glRotatef(-90f, 0f, 0f, 1f);
        for (int i = 0; i < 15; i++) {
            gl.glTranslatef(0.0f, 0.00f, -0.002f); // Disminuir y y z
            gl.glRotatef(1f, 1f, 0f, 0f);
            glu.gluCylinder(q, 0.028f, 0.0f, HEIGHT_PANTS + 0.05, SLICES, SLICES);
        }
        gl.glPopMatrix();
        
        //we create lock front right 4
        gl.glPushMatrix();
        set_hair_material(gl);
        gl.glTranslatef(0.17f, 0.55f, 0.16f);   
        gl.glRotatef(40f, 1f, 0f, 0f);
        gl.glRotatef(25f, 0f, 1f, 0f);
        gl.glRotatef(-90f, 0f, 0f, 1f);
        for (int i = 0; i < 15; i++) {
            gl.glTranslatef(0.0f, 0.00f, -0.002f); // Disminuir y y z
            gl.glRotatef(1f, 1f, 0f, 0f);
            glu.gluCylinder(q, 0.028f, 0.0f, HEIGHT_PANTS + 0.05, SLICES, SLICES);
        }
        gl.glPopMatrix();
        
        //we create lock front right 5
        gl.glPushMatrix();
        set_hair_material(gl);
        gl.glTranslatef(0.2f, 0.53f, 0.14f);   
        gl.glRotatef(40f, 1f, 0f, 0f);
        gl.glRotatef(25f, 0f, 1f, 0f);
        gl.glRotatef(-90f, 0f, 0f, 1f);
        for (int i = 0; i < 10; i++) {
            gl.glTranslatef(0.0f, 0.00f, -0.002f); // Disminuir y y z
            gl.glRotatef(1f, 1f, 0f, 0f);
            glu.gluCylinder(q, 0.028f, 0.0f, HEIGHT_PANTS + 0.05, SLICES, SLICES);
        }
        gl.glPopMatrix();
        
        //we create halo peaks
        gl.glPushMatrix();
        set_hair_material(gl);
        gl.glTranslatef(0.0f, 0.95f, -0.05f);    
        gl.glRotatef(90f, 0f, 0f, 1f);
        for (int i = 0; i < 10; i++) {
            gl.glTranslatef(0.0f, -0.05f, -0.05f); // Disminuir y y z
            gl.glRotatef(80f, 1f, 0f, 0f);
            glu.gluCylinder(q, 0.01f, 0.0f, HEIGHT_PANTS + 0.3, SLICES, SLICES);
        }
        gl.glPopMatrix();
        
        //we create halo intern
        gl.glPushMatrix();
        set_perl_material(gl);
        gl.glTranslatef(0.0f, 0.96f, -0.1f);    
        gl.glRotatef(90f, 1f, 0f, 0f);
        glu.gluCylinder(q, TOP_PANTS, BOTTOM_PANTS, HEIGHT_PANTS - 0.02f, SLICES, SLICES);
        gl.glPopMatrix();
        
        //we create halo intern
        gl.glPushMatrix();
        set_perl_material(gl);
        gl.glTranslatef(0.0f, 1.0f, -0.1f);    
        gl.glRotatef(90f, 1f, 0f, 0f);
        glu.gluCylinder(q, BOTTOM_PANTS, TOP_PANTS, HEIGHT_PANTS - 0.02f, SLICES, SLICES);
        gl.glPopMatrix();
        
        //we create halo extern 
        gl.glPushMatrix();
        set_perl_material(gl);
        gl.glTranslatef(0.0f, 0.96f, -0.1f);    
        gl.glRotatef(90f, 1f, 0f, 0f);
        glu.gluCylinder(q, TOP_PANTS + 0.15f, BOTTOM_PANTS + 0.1f, HEIGHT_PANTS - 0.02f, SLICES, SLICES);
        gl.glPopMatrix();
        
        //we create halo extern 
        gl.glPushMatrix();
        set_perl_material(gl);
        gl.glTranslatef(0.0f, 1.0f, -0.1f);    
        gl.glRotatef(90f, 1f, 0f, 0f);
        glu.gluCylinder(q, BOTTOM_PANTS + 0.1f, TOP_PANTS + 0.15f, HEIGHT_PANTS - 0.02f, SLICES, SLICES);
        gl.glPopMatrix();
        
    }
    
    public void draw_head (GL gl, GLU glu, boolean jump, boolean flex, boolean eyes){
        
        //we create Expresions
        gl.glPushMatrix();
        
        //mouth is different when paimon is jumping
        if (jump==true && flex==false && eyes==false){
            //we create head
                    
            gl.glPushMatrix();
            set_skin_material(gl);
            gl.glTranslatef(0.0f, 0.38f, 0f);
            glu.gluSphere(q, WIDTH_HEAD, SLICES, STACKS);
            gl.glPopMatrix();
            
            //mouth
            gl.glPushMatrix();
            set_black_material(gl);
            gl.glTranslatef(0.0f, 0.25f, 0.225f);        
            glu.gluSphere(q, WIDTH_OPEN_MOUTH, SLICES, STACKS);
            gl.glPopMatrix();
            
            //we create eyelash 1
            
            gl.glPushMatrix();
            set_black_material(gl);
            gl.glTranslatef(-0.13f, 0.514f, 0.25f);
            gl.glRotatef(-70f, 1f, 2f, 0f);
            glu.gluCylinder(q, 0.005, 0.001, 0.027, SLICES, SLICES);
            gl.glPopMatrix();

            //we create eyelash 2
            
            gl.glPushMatrix();
            set_black_material(gl);
            gl.glTranslatef(-0.1f, 0.514f, 0.25f);
            gl.glRotatef(-70f, 1f, 1f, 0f);
            glu.gluCylinder(q, 0.005, 0.001, 0.027, SLICES, SLICES);
            gl.glPopMatrix();

            //we create eyelash 3
            
            gl.glPushMatrix();
            set_black_material(gl);
            gl.glTranslatef(0.13f, 0.514f, 0.25f);
            gl.glRotatef(-70f, 1f, -2f, 0f);
            glu.gluCylinder(q, 0.005, 0.001, 0.027, SLICES, SLICES);
            gl.glPopMatrix();

            //we create eyelash 4
            
            gl.glPushMatrix();
            set_black_material(gl);
            gl.glTranslatef(0.1f, 0.514f, 0.25f);
            gl.glRotatef(-70f, 1f, -1f, 0f);
            glu.gluCylinder(q, 0.005, 0.001, 0.027, SLICES, SLICES);
            gl.glPopMatrix();

            //we create eyes (white)
            
            gl.glPushMatrix();
            set_eyes_material(gl);
            gl.glTranslatef(-0.08f, 0.43f, 0.205f);        
            glu.gluSphere(q, WIDTH_EYES, SLICES, STACKS);
            gl.glTranslatef(0.16f, 0.0f, 0.0f);        
            glu.gluSphere(q, WIDTH_EYES, SLICES, STACKS);
            gl.glPopMatrix();

            //we create eye left (IRIS)
            
            gl.glPushMatrix();
            set_iris_material(gl);
            gl.glTranslatef(-0.1f, 0.44f, 0.258f);        
            glu.gluSphere(q, WIDTH_IRIS, SLICES, STACKS);
            gl.glPopMatrix();

            //we create eye rigth (IRIS)
            
            gl.glPushMatrix();
            set_iris_material(gl);
            gl.glTranslatef(0.1f, 0.44f, 0.258f);        
            glu.gluSphere(q, WIDTH_IRIS, SLICES, STACKS);
            gl.glPopMatrix();

            //we create eyes left (pupil)
            
            gl.glPushMatrix();
            set_white_material(gl);
            gl.glTranslatef(-0.11f, 0.44f, 0.308f);        
            glu.gluSphere(q, WIDTH_PUPILS, SLICES, STACKS);
            gl.glPopMatrix();

            //we create eyes right (pupil)
            
            gl.glPushMatrix();
            set_white_material(gl);
            gl.glTranslatef(0.11f, 0.44f, 0.308f);        
            glu.gluSphere(q, WIDTH_PUPILS, SLICES, STACKS);
            gl.glPopMatrix();
        
            //eyebrown left
            gl.glPushMatrix();
            set_eyebrown_material(gl);
            gl.glTranslatef(-0.02f, 0.53f, 0.154f);   
            gl.glRotatef(-30f, 1f, 1f, -1f);
            gl.glScalef(-0.1f, 0.03f, 0.1f);
            box(gl);      
            gl.glPopMatrix();
            
            //eyebrown right
            gl.glPushMatrix();
            set_eyebrown_material(gl);
            gl.glTranslatef(0.1f, 0.535f, 0.102f); 
            gl.glRotatef(25f, 0f, 1f, -1f);
            gl.glScalef(-0.1f, 0.03f, 0.1f);
            box(gl);    
            gl.glPopMatrix();
        }
        
        else if(jump==false && flex==true && eyes==false){
            //we create head
                   
            gl.glPushMatrix();
            set_skin_material(gl); 
            gl.glTranslatef(0.0f, 0.38f, 0f);
            glu.gluSphere(q, WIDTH_HEAD, SLICES, STACKS);
            gl.glPopMatrix();
            
            //mouth
            gl.glPushMatrix();
            set_black_material(gl);
            gl.glTranslatef(0.0f, 0.25f, 0.225f);        
            glu.gluSphere(q, WIDTH_OPEN_MOUTH, SLICES, STACKS);
            gl.glPopMatrix();
            
            //we create eyelash 1
            
            gl.glPushMatrix();
            set_black_material(gl);
            gl.glTranslatef(-0.13f, 0.514f, 0.25f);
            gl.glRotatef(-70f, 1f, 2f, 0f);
            glu.gluCylinder(q, 0.005, 0.001, 0.027, SLICES, SLICES);
            gl.glPopMatrix();

            //we create eyelash 2
            
            gl.glPushMatrix();
            set_black_material(gl);
            gl.glTranslatef(-0.1f, 0.514f, 0.25f);
            gl.glRotatef(-70f, 1f, 1f, 0f);
            glu.gluCylinder(q, 0.005, 0.001, 0.027, SLICES, SLICES);
            gl.glPopMatrix();

            //we create eyelash 3
            
            gl.glPushMatrix();
            set_black_material(gl);
            gl.glTranslatef(0.13f, 0.514f, 0.25f);
            gl.glRotatef(-70f, 1f, -2f, 0f);
            glu.gluCylinder(q, 0.005, 0.001, 0.027, SLICES, SLICES);
            gl.glPopMatrix();

            //we create eyelash 4
            
            gl.glPushMatrix();
            set_black_material(gl);
            gl.glTranslatef(0.1f, 0.514f, 0.25f);
            gl.glRotatef(-70f, 1f, -1f, 0f);
            glu.gluCylinder(q, 0.005, 0.001, 0.027, SLICES, SLICES);
            gl.glPopMatrix();

            //we create eyes (white)
            
            gl.glPushMatrix();
            set_eyes_material(gl);
            gl.glTranslatef(-0.08f, 0.43f, 0.205f);        
            glu.gluSphere(q, WIDTH_EYES, SLICES, STACKS);
            gl.glTranslatef(0.16f, 0.0f, 0.0f);        
            glu.gluSphere(q, WIDTH_EYES, SLICES, STACKS);
            gl.glPopMatrix();

            //we create eye left (IRIS)
            
            gl.glPushMatrix();
            set_iris_material(gl);
            gl.glTranslatef(-0.1f, 0.44f, 0.258f);        
            glu.gluSphere(q, WIDTH_IRIS, SLICES, STACKS);
            gl.glPopMatrix();

            //we create eye rigth (IRIS)
           
            gl.glPushMatrix();
             set_iris_material(gl);
            gl.glTranslatef(0.1f, 0.44f, 0.258f);        
            glu.gluSphere(q, WIDTH_IRIS, SLICES, STACKS);
            gl.glPopMatrix();

            //we create eyes left (pupil)
            
            gl.glPushMatrix();
            set_white_material(gl);
            gl.glTranslatef(-0.11f, 0.44f, 0.308f);        
            glu.gluSphere(q, WIDTH_PUPILS, SLICES, STACKS);
            gl.glPopMatrix();

            //we create eyes right (pupil)
            
            gl.glPushMatrix();
            set_white_material(gl);
            gl.glTranslatef(0.11f, 0.44f, 0.308f);        
            glu.gluSphere(q, WIDTH_PUPILS, SLICES, STACKS);
            gl.glPopMatrix();
            
            //eyebrown left
            gl.glPushMatrix();
            set_eyebrown_material(gl);
            gl.glTranslatef(-0.03f, 0.51f, 0.154f); 
            gl.glRotatef(-30f, 0f, 0f, 1f);
            gl.glScalef(-0.1f, 0.03f, 0.1f);
            box(gl);    
            gl.glPopMatrix();
            
            //eyebrown right
            gl.glPushMatrix();
            set_eyebrown_material(gl);
            gl.glTranslatef(0.13f, 0.55f, 0.154f); 
            gl.glRotatef(30f, 0f, 0f, 1f);
            gl.glScalef(-0.1f, 0.03f, 0.1f);
            box(gl);    
            gl.glPopMatrix();
        }
        
        else if (jump == false && flex == false && eyes==false){
            //we create head
            set_skin_material(gl);        
            gl.glPushMatrix();
            gl.glTranslatef(0.0f, 0.38f, 0f);
            glu.gluSphere(q, WIDTH_HEAD, SLICES, STACKS);
            gl.glPopMatrix();
            
            //mouth
            gl.glPushMatrix();
            set_black_material(gl);
            gl.glTranslatef(0.1f, 0.27f, 0.175f);   
            gl.glRotatef(20f, 1f, 0f, 0f);
            gl.glScalef(-0.2f, 0.03f, 0.1f);
            box(gl);
            gl.glPopMatrix();
            
            //we create eyelash 1
            set_black_material(gl);
            gl.glPushMatrix();
            gl.glTranslatef(-0.13f, 0.514f, 0.25f);
            gl.glRotatef(-70f, 1f, 2f, 0f);
            glu.gluCylinder(q, 0.005, 0.001, 0.027, SLICES, SLICES);
            gl.glPopMatrix();

            //we create eyelash 2
            set_black_material(gl);
            gl.glPushMatrix();
            gl.glTranslatef(-0.1f, 0.514f, 0.25f);
            gl.glRotatef(-70f, 1f, 1f, 0f);
            glu.gluCylinder(q, 0.005, 0.001, 0.027, SLICES, SLICES);
            gl.glPopMatrix();

            //we create eyelash 3
            set_black_material(gl);
            gl.glPushMatrix();
            gl.glTranslatef(0.13f, 0.514f, 0.25f);
            gl.glRotatef(-70f, 1f, -2f, 0f);
            glu.gluCylinder(q, 0.005, 0.001, 0.027, SLICES, SLICES);
            gl.glPopMatrix();

            //we create eyelash 4
            set_black_material(gl);
            gl.glPushMatrix();
            gl.glTranslatef(0.1f, 0.514f, 0.25f);
            gl.glRotatef(-70f, 1f, -1f, 0f);
            glu.gluCylinder(q, 0.005, 0.001, 0.027, SLICES, SLICES);
            gl.glPopMatrix();

            //we create eyes (white)
            set_eyes_material(gl);
            gl.glPushMatrix();
            gl.glTranslatef(-0.08f, 0.43f, 0.205f);        
            glu.gluSphere(q, WIDTH_EYES, SLICES, STACKS);
            gl.glTranslatef(0.16f, 0.0f, 0.0f);        
            glu.gluSphere(q, WIDTH_EYES, SLICES, STACKS);
            gl.glPopMatrix();

            //we create eye left (IRIS)
            set_iris_material(gl);
            gl.glPushMatrix();
            gl.glTranslatef(-0.1f, 0.44f, 0.258f);        
            glu.gluSphere(q, WIDTH_IRIS, SLICES, STACKS);
            gl.glPopMatrix();

            //we create eye rigth (IRIS)
            set_iris_material(gl);
            gl.glPushMatrix();
            gl.glTranslatef(0.1f, 0.44f, 0.258f);        
            glu.gluSphere(q, WIDTH_IRIS, SLICES, STACKS);
            gl.glPopMatrix();

            //we create eyes left (pupil)
            set_white_material(gl);
            gl.glPushMatrix();
            gl.glTranslatef(-0.11f, 0.44f, 0.308f);        
            glu.gluSphere(q, WIDTH_PUPILS, SLICES, STACKS);
            gl.glPopMatrix();

            //we create eyes right (pupil)
            set_white_material(gl);
            gl.glPushMatrix();
            gl.glTranslatef(0.11f, 0.44f, 0.308f);        
            glu.gluSphere(q, WIDTH_PUPILS, SLICES, STACKS);
            gl.glPopMatrix();
            
            //eyebrown left
            gl.glPushMatrix();
            set_eyebrown_material(gl);
            gl.glTranslatef(-0.02f, 0.51f, 0.154f); 
            gl.glRotatef(-30f, 1f, 1f, 0f);
            gl.glScalef(-0.1f, 0.03f, 0.1f);
            box(gl);    
            gl.glPopMatrix();
            
            //eyebrown right
            gl.glPushMatrix();
            set_eyebrown_material(gl);
            gl.glTranslatef(0.1f, 0.54f, 0.105f); 
            gl.glRotatef(26f, 0f, 1f, 0f);
            gl.glScalef(-0.1f, 0.03f, 0.1f);
            box(gl);    
            gl.glPopMatrix();
        }
        
        else if (jump == false && flex == true && eyes==true){
            //we create head
            set_skin_material(gl);        
            gl.glPushMatrix();
            gl.glTranslatef(0.0f, 0.38f, 0f);
            glu.gluSphere(q, WIDTH_HEAD, SLICES, STACKS);
            gl.glPopMatrix();
            
            //mouth
            gl.glPushMatrix();
            set_black_material(gl);
            gl.glTranslatef(0.1f, 0.27f, 0.175f);   
            gl.glRotatef(20f, 1f, 0f, 0f);
            gl.glScalef(-0.2f, 0.03f, 0.1f);
            box(gl);
            gl.glPopMatrix();
            
            //eye left 1
            gl.glPushMatrix();
            set_black_material(gl);
            gl.glTranslatef(-0.02f, 0.44f, 0.28f); 
            gl.glRotatef(90f, 1f, 0f, 0f);
            gl.glRotatef(-40f, 0, 1f, 0f);
            gl.glScalef(-0.11f, 0.02f, 0.024f);
            box(gl);    
            gl.glPopMatrix();
            
            //eye left 2
            gl.glPushMatrix();
            set_black_material(gl);
            gl.glTranslatef(-0.02f, 0.44f, 0.28f); 
            gl.glRotatef(90f, 1f, 0f, 0f);
            gl.glRotatef(40f, 0, 1f, 0f);
            gl.glScalef(-0.13f, 0.02f, 0.024f);
            box(gl);    
            gl.glPopMatrix();
            
            //eye right 1
            gl.glPushMatrix();
            set_black_material(gl);
            gl.glTranslatef(0.05f, 0.405f, 0.28f); 
            gl.glRotatef(90f, 1f, 0f, 0f);
            gl.glRotatef(-140f, 0, 1f, 0f);
            gl.glScalef(-0.13f, 0.02f, 0.024f);
            box(gl);    
            gl.glPopMatrix();
            
            //eye right 2
            gl.glPushMatrix();
            set_black_material(gl);
            gl.glTranslatef(0.045f, 0.41f, 0.28f); 
            gl.glRotatef(90f, 1f, 0f, 0f);
            gl.glRotatef(140f, 0, 1f, 0f);
            gl.glScalef(-0.11f, 0.02f, 0.024f);
            box(gl);    
            gl.glPopMatrix();
            
        }
        
        else if (jump == false && flex == false && eyes==true){
            //we create head
            set_skin_material(gl);        
            gl.glPushMatrix();
            gl.glTranslatef(0.0f, 0.38f, 0f);
            glu.gluSphere(q, WIDTH_HEAD, SLICES, STACKS);
            gl.glPopMatrix();
            
            //mouth
            gl.glPushMatrix();
            set_black_material(gl);
            gl.glTranslatef(0.1f, 0.27f, 0.175f);   
            gl.glRotatef(20f, 1f, 0f, 0f);
            gl.glScalef(-0.2f, 0.03f, 0.1f);
            box(gl);
            gl.glPopMatrix();
            
             
            //eye left 1
            gl.glPushMatrix();
            set_black_material(gl);
            gl.glTranslatef(-0.015f, 0.37f, 0.28f); 
            gl.glRotatef(90f, 1f, 0f, 0f);
            gl.glRotatef(-40f, 0, 1f, 0f);
            gl.glScalef(-0.12f, 0.02f, 0.024f);
            box(gl);    
            gl.glPopMatrix();
            
            //eye left 2
            gl.glPushMatrix();
            set_black_material(gl);
            gl.glTranslatef(-0.02f, 0.44f, 0.28f); 
            gl.glRotatef(90f, 1f, 0f, 0f);
            gl.glRotatef(40f, 0, 1f, 0f);
            gl.glScalef(-0.13f, 0.02f, 0.024f);
            box(gl);    
            gl.glPopMatrix();
            
            //eye right 1
            gl.glPushMatrix();
            set_black_material(gl);
            gl.glTranslatef(0.05f, 0.35f, 0.28f); 
            gl.glRotatef(90f, 1f, 0f, 0f);
            gl.glRotatef(-140f, 0, 1f, 0f);
            gl.glScalef(-0.13f, 0.02f, 0.024f);
            box(gl);    
            gl.glPopMatrix();
            
            //eye right 2
            gl.glPushMatrix();
            set_black_material(gl);
            gl.glTranslatef(0.045f, 0.41f, 0.28f); 
            gl.glRotatef(90f, 1f, 0f, 0f);
            gl.glRotatef(140f, 0, 1f, 0f);
            gl.glScalef(-0.11f, 0.02f, 0.024f);
            box(gl);    
            gl.glPopMatrix();
        }
        
        
        gl.glPopMatrix();
    }
    
    public void draw_legs(GL gl, GLU glu, char c, boolean left) {
        gl.glPushMatrix();

        //we orientate axes if paimon is jumping or is walking or flex body
        if (c == 'Q') {
            gl.glTranslatef(0f, -0.1f, -0.2f);
            gl.glRotatef(30, -100f, 0f, 0f);
        }

        if (c == 'W') {
            gl.glTranslatef(0f, -0.05f, -0.1f);
            if (left) {
                gl.glRotatef(30, -100f, -100f, 0f);
            } else {
                gl.glRotatef(30, -100f, 100f, 0f);
            }
        }
        
        if (c == 'E') {
            gl.glTranslatef(0f, -0.1f, -0.2f);
            gl.glRotatef(30, -100f, 0f, 0f);
        }
        
        if (c == 'A') {
            gl.glTranslatef(0f, -0.1f, -0.9f);
            gl.glRotatef(-50, 100f, 0f, 0f);
        }
        if (c == 'S') {
            gl.glTranslatef(0f, -0.65f, -0.7f);
            gl.glRotatef(-90, 100f, 0f, 0f);
                     
        }

        //we create legs
        
        gl.glPushMatrix();
        set_skin_material(gl);
        if (left) {
            gl.glTranslatef(-0.15f, -0.70f, 0f);
        } else {
            gl.glTranslatef(0.15f, -0.70f, 0f);
        }
        gl.glRotatef(90f, 1f, 0f, 0f);
        glu.gluCylinder(q, 0.10f, WIDTH_LEGS, HEIGHT_LEGS, SLICES, STACKS);
        gl.glRotatef(90f, -1f, 0f, 0f);
        gl.glTranslatef(0f, -HEIGHT_LEGS, 0f);
        gl.glRotatef(90f, 1f, 0f, 0f);
        glu.gluDisk(q, 0f, WIDTH_LEGS, SLICES, STACKS);
        gl.glPopMatrix();
        
        
        //we create legs (details 1)
        
        gl.glPushMatrix();
        set_perl_material(gl);
        if (left) {
            gl.glTranslatef(-0.15f, -0.70f, 0f);
        } else {
            gl.glTranslatef(0.15f, -0.70f, 0f);
        }
        gl.glTranslatef(0f, -HEIGHT_LEGS + 0.15f, 0f);
        gl.glRotatef(-90f, 1f, 0f, 0f);
        glu.gluCylinder(q, WIDTH_LEGS, WIDTH_LEGS + 0.1f, HEIGHT_LEGS - 0.5f, SLICES, STACKS);
        gl.glPopMatrix();
        
        //we create legs (details 2)
        
        gl.glPushMatrix();
        set_white_material(gl);
        if (left) {
            gl.glTranslatef(-0.15f, -0.70f, 0f);
        } else {
            gl.glTranslatef(0.15f, -0.70f, 0f);
        }
        gl.glTranslatef(0f, -HEIGHT_LEGS, 0f);
        gl.glRotatef(-90f, 1f, 0f, 0f);
        glu.gluCylinder(q, WIDTH_LEGS + 0.005, WIDTH_LEGS + 0.015, HEIGHT_LEGS - 0.43f, SLICES, STACKS);
        gl.glPopMatrix();

        //we create shoes
        
        gl.glPushMatrix();
        set_perl_material(gl);
        if (left) {
            gl.glTranslatef(-0.206f, -1.44f, -0.07f);
            gl.glScalef(WIDTH_TACON + 0.06f, HEIGHT_TACON, 0.07f);
        } else {
            gl.glTranslatef(0.206f, -1.44f, -0.07f);
            gl.glScalef(-WIDTH_TACON - 0.06f, HEIGHT_TACON, 0.07f);
        }
        box(gl);
        gl.glPopMatrix();
        
        gl.glPushMatrix();
        if (left) {
            gl.glTranslatef(-0.15f, -1.3567f, 0.12f);
            gl.glRotatef(-10f, -1f, 0f, 0f);
        } else {
            gl.glTranslatef(0.15f, -1.3567f, 0.12f);
            gl.glRotatef(-10f, -1f, 0f, 0f);
        }
        gl.glRotatef(90f, 1f, 0f, 0f);
        glu.gluDisk(q, 0f, WIDTH_TACON, SLICES, STACKS);
        glu.gluCylinder(q, WIDTH_TACON, WIDTH_TACON, HEIGHT_TACON + 0.02, SLICES, STACKS);
        gl.glRotatef(90f, -1f, 0f, 0f);
        gl.glTranslatef(0f, -HEIGHT_TACON, 0f);
        gl.glRotatef(90f, 1f, 0f, 0f);
        glu.gluDisk(q, 0f, WIDTH_TACON, SLICES, STACKS);
        gl.glPopMatrix();
        
        
        gl.glPushMatrix();
        set_white_material(gl);
        if (left) {
            gl.glTranslatef(-0.206f, -1.42f, 0.11f);
            gl.glRotatef(82f, -1f, 0f, 0f);
            gl.glScalef(WIDTH_TACON + 0.06f, HEIGHT_TACON + 0.14f, 0.065f);
        } else {
            gl.glTranslatef(0.206f, -1.42f, 0.11f);
            gl.glRotatef(82f, -1f, 0f, 0f);
            gl.glScalef(-WIDTH_TACON - 0.06f, HEIGHT_TACON + 0.14f, 0.065f);
        }
        box(gl);
        gl.glPopMatrix();
        
        gl.glPopMatrix();
    }

     
    public void draw_arm_left (GL gl, GLU glu, char c){
        gl.glPushMatrix();
        set_skin_material(gl);
        //we orientate axes if paimon is walking or is jumping or flex body or criying
        if (c=='W'){
            gl.glTranslatef(-0.35f, 0.15f, -0.01f);  
            glu.gluSphere(q, WIDTH_HANDS, SLICES, STACKS);
        }
        if (c=='Q'){  
            gl.glTranslatef(-0.35f, -0.58f, 0.15f);  
            glu.gluSphere(q, WIDTH_HANDS, SLICES, STACKS);
        }
        if (c=='E'){  
            gl.glTranslatef(-0.35f, -0.48f, -0.25f);  
            glu.gluSphere(q, WIDTH_HANDS, SLICES, STACKS);
        }
        if (c=='A'){  
            gl.glTranslatef(-0.35f, -0.48f, -0.25f);  
            glu.gluSphere(q, WIDTH_HANDS, SLICES, STACKS);
        }
        if (c=='S'){  
            gl.glTranslatef(-0.35f, -0.6f, -0.0f);  
            glu.gluSphere(q, WIDTH_HANDS, SLICES, STACKS);
        }
        if (c=='D'){  
            gl.glTranslatef(-0.1f, 0.44f, 0.30f); 
            glu.gluSphere(q, WIDTH_HANDS, SLICES, STACKS);
            gl.glPushMatrix();
            set_white_material(gl);
            gl.glTranslatef(-0.095f, -0.4f, -0.2f); 
            gl.glRotatef(-70, 1.0f, 0.0f, 0.0f);
            gl.glRotatef(15, 0.0f, 1.0f, 0.0f);
            glu.gluCylinder(q, WIDTH_ARMS - 0.001f, WIDTH_ARMS - 0.001f, HEIGHT_ARMS + 0.05f, SLICES, STACKS);
            gl.glPopMatrix();
        }
        if (c==' '){
            gl.glTranslatef(-0.35f, -0.52f, 0f);
            glu.gluSphere(q, WIDTH_HANDS, SLICES, STACKS);
        }    
        gl.glPopMatrix();
        
        
        //we create left arm
        gl.glPushMatrix();
        set_white_material(gl);
        gl.glTranslatef(-0.24f, -0.2f, 0f);        
        gl.glRotatef(90f, 1f, -0.20f, 0f);
        if (c=='W'){
            gl.glRotatef(150, 0f, -100f, 0f);
        }
        if (c=='Q'){
            gl.glRotatef(20, -1f, 0f, 0f);
        }
        if (c=='E'){
            gl.glRotatef(60, 1.0f, 0.0f, -1.0f);
        }
        if (c=='A'){
            gl.glRotatef(60, 1.0f, 0.0f, -1.0f);
        }
        if (c=='D'){
            gl.glRotatef(175, 0.0f, 1.0f, 0.0f);
            gl.glRotatef(-22, 1.0f, 0.0f, 0.0f);
        }
        glu.gluCylinder(q, WIDTH_ARMS, WIDTH_ARMS, HEIGHT_ARMS, SLICES, STACKS);
        glu.gluSphere(q, WIDTH_ARMS, SLICES, STACKS);
        gl.glRotatef(90f, -1f, 0.20f, 0f);
        gl.glTranslatef(0f, -HEIGHT_ARMS, 0f);    
        gl.glRotatef(90f, 1f, -0.20f, 0f);
        //we create manga
        gl.glTranslatef(-0.07f, 0.012f, -0.15f);
        draw_torus(gl, 0.045f, 0.060f, SLICES, STACKS);
        
        
        //we create manga 2
        
        gl.glPushMatrix();
        set_perl_material(gl);
        gl.glTranslatef(0.0f, 0.012f, -0.1f);
        glu.gluCylinder(q, WIDTH_ARMS + 0.14f, WIDTH_ARMS, HEIGHT_ARMS - 0.2f, SLICES, STACKS);
        set_white_material(gl);
        gl.glPopMatrix();
        
        if (c==' '){
            glu.gluDisk(q, 0f, WIDTH_ARMS, SLICES, STACKS);
        }
        
        gl.glPopMatrix();
     }
     
     
    public void draw_arm_right (GL gl, GLU glu, char c){
         
        
        gl.glPushMatrix();
        set_skin_material(gl);
        
        //we orientate axes if paimon is walking or is jumping
        if (c=='W'){
            gl.glTranslatef(0.35f, 0.15f, -0.01f);  
            glu.gluSphere(q, WIDTH_HANDS, SLICES, STACKS);
        }
        if (c=='Q'){  
            gl.glTranslatef(0.35f, -0.58f, 0.15f);  
            glu.gluSphere(q, WIDTH_HANDS, SLICES, STACKS);
        }
        if (c=='E'){  
            gl.glTranslatef(0.35f, -0.48f, -0.25f);  
            glu.gluSphere(q, WIDTH_HANDS, SLICES, STACKS);
        }
        if (c=='A'){  
            gl.glTranslatef(0.35f, -0.48f, -0.25f);  
            glu.gluSphere(q, WIDTH_HANDS, SLICES, STACKS);
        }
        if (c=='S'){  
            gl.glTranslatef(0.35f, -0.6f, -0.0f);  
            glu.gluSphere(q, WIDTH_HANDS, SLICES, STACKS);
        }
        if (c=='D'){  
            gl.glTranslatef(0.1f, 0.44f, 0.30f); 
            glu.gluSphere(q, WIDTH_HANDS, SLICES, STACKS);
            gl.glPushMatrix();
            set_white_material(gl);
            gl.glTranslatef(0.095f, -0.4f, -0.2f); 
            gl.glRotatef(-70, 1.0f, 0.0f, 0.0f);
            gl.glRotatef(-15, 0.0f, 1.0f, 0.0f);
            glu.gluCylinder(q, WIDTH_ARMS - 0.001f, WIDTH_ARMS - 0.001f, HEIGHT_ARMS + 0.05f, SLICES, STACKS);
            gl.glPopMatrix();
        }
        if (c==' '){
            gl.glTranslatef(0.35f, -0.52f, 0f);
            glu.gluSphere(q, WIDTH_HANDS, SLICES, STACKS);
        }          
        gl.glPopMatrix();
        
        //we create right arm
        
        gl.glPushMatrix();
        set_white_material(gl);
        gl.glTranslatef(0.24f, -0.2f, 0f);               
        gl.glRotatef(90f, 1f, 0.20f, 0f);
        if (c=='W'){
            gl.glRotatef(150, 0f, 100f, 0f);
        }
        if (c=='Q'){
            gl.glRotatef(20, -1f, 0f, 0f);
        }
        if (c=='E'){
            gl.glRotatef(60, 1.0f, 0.0f, 1.0f);
        }
        if (c=='A'){
            gl.glRotatef(60, 1.0f, 0.0f, 1.0f);
        }
        if (c=='D'){
            gl.glRotatef(21, 1.0f, 0.0f, 0.0f);
            gl.glRotatef(185, 0.0f, 1.0f, 0.0f);
            
        }
        glu.gluCylinder(q, WIDTH_ARMS, WIDTH_ARMS, HEIGHT_ARMS, SLICES, STACKS);
        glu.gluSphere(q, WIDTH_ARMS, SLICES, STACKS); 
        gl.glRotatef(90f, -1f, -0.20f, 0f);    
        gl.glTranslatef(0f, -HEIGHT_ARMS, 0f);     
        gl.glRotatef(90f, 1f, 0.20f, 0f);
        //we create manga
        gl.glTranslatef(0.07f, 0.012f, -0.15f);
        draw_torus(gl, 0.045f, 0.060f, SLICES, STACKS);
        
        //we create manga 2
        
        gl.glPushMatrix();
        set_perl_material(gl);
        gl.glTranslatef(0.01f, 0.0f, -0.1f);
        glu.gluCylinder(q, WIDTH_ARMS + 0.14f, WIDTH_ARMS, HEIGHT_ARMS - 0.2f, SLICES, STACKS);
        gl.glPopMatrix();
        
        if (c==' ')
            set_white_material(gl);
            glu.gluDisk(q, 0f, WIDTH_ARMS, SLICES, STACKS);
        gl.glPopMatrix();
        
        
     }
     

    public void draw_torus (GL gl, float R, float r, int N, int n){
        
        int maxn= 1000;
        n=Math.min(n,maxn-1);
        N=Math.min(N,maxn-1);
        float rr=1.5f*r;
        double dv=2*Math.PI/n;
        double dw=2*Math.PI/N;
        double v;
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
     
    

     
     
    public void set_skin_material (GL gl){    
        float[] mat_ambient ={1.0f,0.8f, 0.7f, 0.9f};
        float[] mat_diffuse ={0.59f,0.44f,0.41f,0.9f};
        float shine = 100f;
        
        gl.glMaterialfv(GL.GL_FRONT_AND_BACK,GL.GL_AMBIENT,mat_ambient, 0);
        gl.glMaterialfv(GL.GL_FRONT_AND_BACK,GL.GL_DIFFUSE,mat_diffuse,0);
        gl.glMaterialf(GL.GL_FRONT_AND_BACK,GL.GL_SHININESS,shine);
        
    }
    
    
    public void set_shirt_material (GL gl){    
   
        float mat_ambient[]={ 0.5f, 0.45f, 0.3f, 1.0f };
        float[] mat_diffuse ={ 0.8f,0.8f,0.8f,1.0f};
        float mat_specular[]={ 0.4f, 0.3f, 0.2f, 1.0f };
        float shine=128f;
        
        gl.glMaterialfv(GL.GL_FRONT_AND_BACK,GL.GL_AMBIENT,mat_ambient, 0);
        gl.glMaterialfv(GL.GL_FRONT_AND_BACK,GL.GL_DIFFUSE,mat_diffuse,0);
        gl.glMaterialfv(GL.GL_FRONT_AND_BACK,GL.GL_SPECULAR,mat_specular,0);
        gl.glMaterialf(GL.GL_FRONT_AND_BACK,GL.GL_SHININESS,shine);
        
    }
    
    public void set_yellow_material (GL gl){
        
        float[] mat_ambient ={ 1.0f,1.0f,0.25f,1.0f};
        float[] mat_diffuse ={ 0.1f,0.1f,0.1f,1.0f};
        float[] mat_specular ={ 0.25f,0.34f,0.52f,1.0f};
        float shine =5.0f ;
        
        gl.glMaterialfv(GL.GL_FRONT_AND_BACK,GL.GL_AMBIENT,mat_ambient, 0);
        gl.glMaterialfv(GL.GL_FRONT_AND_BACK,GL.GL_DIFFUSE,mat_diffuse,0);
        gl.glMaterialfv(GL.GL_FRONT_AND_BACK,GL.GL_SPECULAR,mat_specular,0);
        gl.glMaterialf(GL.GL_FRONT_AND_BACK,GL.GL_SHININESS,shine);
        
    }
    
    public void set_hair_material (GL gl){
        
        float[] mat_ambient ={ 0.75f,0.74f,0.72f,0.0f};
        float[] mat_diffuse ={ 0.1f,0.1f,0.1f,1.0f};
        float[] mat_specular ={ 0.25f,0.34f,0.52f,1.0f};
        float shine =5.0f ;
        
        gl.glMaterialfv(GL.GL_FRONT_AND_BACK,GL.GL_AMBIENT,mat_ambient, 0);
        gl.glMaterialfv(GL.GL_FRONT_AND_BACK,GL.GL_DIFFUSE,mat_diffuse,0);
        gl.glMaterialfv(GL.GL_FRONT_AND_BACK,GL.GL_SPECULAR,mat_specular,0);
        gl.glMaterialf(GL.GL_FRONT_AND_BACK,GL.GL_SHININESS,shine);
        
    }
    
    public void set_eyebrown_material (GL gl){
        
        float[] mat_ambient ={ 0.60f,0.60f,0.60f,0.0f};
        float[] mat_diffuse ={ 0.1f,0.1f,0.1f,1.0f};
        float[] mat_specular ={ 0.25f,0.34f,0.52f,1.0f};
        float shine =5.0f ;
        
        gl.glMaterialfv(GL.GL_FRONT_AND_BACK,GL.GL_AMBIENT,mat_ambient, 0);
        gl.glMaterialfv(GL.GL_FRONT_AND_BACK,GL.GL_DIFFUSE,mat_diffuse,0);
        gl.glMaterialfv(GL.GL_FRONT_AND_BACK,GL.GL_SPECULAR,mat_specular,0);
        gl.glMaterialf(GL.GL_FRONT_AND_BACK,GL.GL_SHININESS,shine);
        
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
    
    public void set_iris_material (GL gl){
        
        float[] mat_ambient ={0.25f,0.34f,0.52f,1.0f };
        float[] mat_diffuse ={0.1f,0.1f,0.1f,1.0f};
        float[] mat_specular ={0.5f,0.5f,0.5f,1.0f};
        float shine =20.0f ;
        
        gl.glMaterialfv(GL.GL_FRONT_AND_BACK,GL.GL_AMBIENT,mat_ambient, 0);
        gl.glMaterialfv(GL.GL_FRONT_AND_BACK,GL.GL_DIFFUSE,mat_diffuse,0);
        gl.glMaterialfv(GL.GL_FRONT_AND_BACK,GL.GL_SPECULAR,mat_specular,0);
        gl.glMaterialf(GL.GL_FRONT_AND_BACK,GL.GL_SHININESS,shine);
        
    }
    
    public void set_lips_material (GL gl){
        
        float[] mat_ambient ={ 0.98f,0.81f,0.77f,0.9f};
        float[] mat_diffuse ={ 0.1f,0.1f,0.1f,1.0f};
        float[] mat_specular ={ 0.25f,0.34f,0.52f,1.0f};
        float shine =5.0f ;
        
        gl.glMaterialfv(GL.GL_FRONT_AND_BACK,GL.GL_AMBIENT,mat_ambient, 0);
        gl.glMaterialfv(GL.GL_FRONT_AND_BACK,GL.GL_DIFFUSE,mat_diffuse,0);
        gl.glMaterialfv(GL.GL_FRONT_AND_BACK,GL.GL_SPECULAR,mat_specular,0);
        gl.glMaterialf(GL.GL_FRONT_AND_BACK,GL.GL_SHININESS,shine);
        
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
    
    
    public void set_eyes_material (GL gl){
        
        float mat_ambient[]={1.0f,1.0f,1.0f,1.0f};
        float mat_diffuse[]={1.0f,1.0f,1.0f,1.0f};
        float mat_specular[]={0.8f,0.8f,0.8f,1.0f};
        float shine=51.2f;    
                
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
    
    public void set_perl_material (GL gl){
        
        float mat_ambient[]={0.94f,0.56f,0.45f,0.70f};
        float mat_diffuse[]={1.0f,0.829f,0.829f,0.922f};
        float mat_specular[]={0.296648f,0.296648f,0.296648f,0.922f};
        float shine=11.264f;    
                
        gl.glMaterialfv(GL.GL_FRONT_AND_BACK,GL.GL_AMBIENT,mat_ambient, 0);
        gl.glMaterialfv(GL.GL_FRONT_AND_BACK,GL.GL_DIFFUSE,mat_diffuse,0);
        gl.glMaterialfv(GL.GL_FRONT_AND_BACK,GL.GL_SPECULAR,mat_specular,0);
        gl.glMaterialf(GL.GL_FRONT_AND_BACK,GL.GL_SHININESS,shine);
        
    }
    
    public void set_grey_material (GL gl){
        
        float mat_ambient[]={0.07f,0.07f,0.07f,0.0f};
        float mat_diffuse[]={1.0f,1.0f,1.0f,1.0f};
        float mat_specular[]={0.8f,0.8f,0.8f,1.0f};
        float shine=125.2f;    
                
        gl.glMaterialfv(GL.GL_FRONT_AND_BACK,GL.GL_AMBIENT,mat_ambient, 0);
        gl.glMaterialfv(GL.GL_FRONT_AND_BACK,GL.GL_DIFFUSE,mat_diffuse,0);
        gl.glMaterialfv(GL.GL_FRONT_AND_BACK,GL.GL_SPECULAR,mat_specular,0);
        gl.glMaterialf(GL.GL_FRONT_AND_BACK,GL.GL_SHININESS,shine);
        
//        float[] lightPosition = { 0.0f, 0.0f, 1.0f, 0.0f }; 
//        float[] lightColor = { 1.0f, 1.0f, 1.0f, 1.0f };
//        gl.glLightfv(GL.GL_LIGHT0, GL.GL_POSITION, lightPosition, 0); 
//        gl.glLightfv(GL.GL_LIGHT0, GL.GL_DIFFUSE, lightColor, 0);

        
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
    
    public void fondo(GL gl, GLU glu, Texture t){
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
    
    
}