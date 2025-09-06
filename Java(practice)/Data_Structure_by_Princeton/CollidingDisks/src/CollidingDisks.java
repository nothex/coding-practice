/******************************************************************************
 *  Compilation:  javac-algs4 CollidingDisks.java
 *  Execution:    java-algs4 CollidingDisks n
 *
 *  Simulates the motion of n hard disks, subject to the laws of elastic
 *  collisions. This program is intended to test that algs4.jar is properly
 *  installed.
 *
 ******************************************************************************/

import edu.princeton.cs.algs4.CollisionSystem;
import edu.princeton.cs.algs4.Particle;
import edu.princeton.cs.algs4.StdDraw;

import java.util.Scanner;

public class CollidingDisks {
    public static void main(String[] args) {
        // number of particles (default 20)
        System.out.println("Enter number of particles to show for collision (between 0 and 300)");
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt();

        // enable double buffering to support animations
        StdDraw.enableDoubleBuffering();

        // create the n particles
        Particle[] particles = new Particle[n];
        for (int i = 0; i < n; i++) {
            particles[i] = new Particle();
        }

        // simulate the system
        CollisionSystem system = new CollisionSystem(particles);
        system.simulate(Double.POSITIVE_INFINITY);
    }
}