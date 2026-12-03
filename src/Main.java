import java.awt.Color;

public class Main {

    public static void main(String[] args) {
        Turtle bob = new Turtle();
        bob.speed(1);
        bob.hide();
        bob.bgcolor(new Color(18, 30, 54));

        double centerX = 0;
        double centerY = -20;

        bob.penColor(new Color(210, 240, 255));
        bob.width(7);

        for (int arm = 0; arm < 6; arm++) {
            double mainAngle = arm * 60;

            bob.up();
            bob.setPosition(centerX, centerY);
            bob.down();
            bob.setDirection(mainAngle);
            bob.forward(130);

            int[] branchDistances = {55, 95};
            int[] chevronLengths = {35, 25};

            for (int i = 0; i < branchDistances.length; i++) {
                double dist = branchDistances[i];
                double len = chevronLengths[i];
                double rad = Math.toRadians(mainAngle);
                double branchX = centerX + dist * Math.cos(rad);
                double branchY = centerY + dist * Math.sin(rad);

                for (int side = -1; side <= 1; side += 2) {
                    bob.up();
                    bob.setPosition(branchX, branchY);
                    bob.down();
                    bob.setDirection(mainAngle + (side * 45));
                    bob.forward(len);
                }
            }
        }

        bob.penColor(Color.WHITE);
        bob.width(4);
        bob.up();
        bob.setPosition(centerX + 35, centerY);
        bob.down();
        for (int side = 0; side < 6; side++) {
            bob.setDirection(120 + (side * 60));
            bob.forward(35);
        }


        bob.penColor(new Color(18, 30, 54)); // Dark navy eyes & smile
        bob.width(8);

        double[] eyeOffsetsX = {-14, 14};
        for (double offsetX : eyeOffsetsX) {
            bob.up();
            bob.setPosition(centerX + offsetX, centerY + 10);
            bob.down();
            bob.forward(1);
        }

        bob.width(4);
        bob.up();
        bob.setPosition(centerX - 14, centerY - 6);
        bob.down();
        for (int step = -14; step <= 14; step += 2) {
            double smileX = centerX + step;
            double smileY = (centerY - 13) + (0.035 * step * step);
            bob.setPosition(smileX, smileY);
        }

        bob.penColor(new Color(215, 25, 32)); // Festive red
        bob.width(10);
        double hatBaseX = 32;
        double hatBaseY = 95;
        double hatTipX = 115;
        double hatTipY = 185;
        int hatSteps = 60;

        for (int step = 0; step <= hatSteps; step++) {
            double t = (double) step / hatSteps;
            double currentWidth = 105 * (1.0 - t);

            double spineX = hatBaseX + t * (hatTipX - hatBaseX);
            double spineY = hatBaseY + t * (hatTipY - hatBaseY) - (18 * t * t);

            double tiltRad = Math.toRadians(-25);
            double halfSpanX = (currentWidth / 2.0) * Math.cos(tiltRad);
            double halfSpanY = (currentWidth / 2.0) * Math.sin(tiltRad);

            bob.up();
            bob.setPosition(spineX - halfSpanX, spineY - halfSpanY);
            bob.down();
            bob.setPosition(spineX + halfSpanX, spineY + halfSpanY);
        }

        bob.width(16);
        bob.up();
        bob.setPosition(105, 165);
        bob.down();
        bob.setPosition(135, 130);

        bob.penColor(Color.WHITE);
        bob.width(26);
        double brimTiltRad = Math.toRadians(-25);
        double brimSpanX = 56 * Math.cos(brimTiltRad);
        double brimSpanY = 56 * Math.sin(brimTiltRad);

        bob.up();
        bob.setPosition(hatBaseX - brimSpanX, hatBaseY - brimSpanY);
        bob.down();
        bob.setPosition(hatBaseX + brimSpanX, hatBaseY + brimSpanY);

        bob.width(34);
        bob.up();
        bob.setPosition(138, 125);
        bob.down();
        bob.forward(1);

        bob.penColor(new Color(180, 215, 245));
        bob.width(5);
        double[][] bgSnow = {
                {-220, 170}, {-170, -140}, {210, -130}, {-240, 20},
                {230, 40},   {-120, 190},  {180, 210},  {-60, -200},
                {90, -190},  {-190, 100},  {240, -60},  {10, 220}
        };

        for (double[] dot : bgSnow) {
            bob.up();
            bob.setPosition(dot[0], dot[1]);
            bob.down();
            bob.forward(1);
        }
    }
}