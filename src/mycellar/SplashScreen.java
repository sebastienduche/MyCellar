package mycellar;

import javax.imageio.ImageIO;
import javax.swing.JPanel;
import javax.swing.Timer;
import java.awt.Dimension;
import java.awt.Frame;
import java.awt.Graphics;
import java.awt.Toolkit;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.Serial;
import java.net.URL;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * <p>Titre : Cave à vin</p>
 * <p>Description : Votre description</p>
 * <p>Copyright : Copyright (c) 2005</p>
 * <p>Société : Seb Informatique</p>
 *
 * @author Sébastien Duché
 * @version 0.9
 * @since 12/12/26
 */

class SplashScreen extends JPanel {
  @Serial
  private static final long serialVersionUID = -5527379907989703970L;
  private BufferedImage image = null;
  private int w, h;
  private Frame f;
  private Timer timer;

  public SplashScreen() {
    URL stream = getClass().getClassLoader().getResource("resources/SebInformatique.jpg");

    if (stream != null) {
      try {
        image = ImageIO.read(stream);
      } catch (IOException e) {
        Program.Debug("ERROR: Splashscreen: Unable to read image!");
        Program.Debug(e.getMessage());
      }

      if (image != null) {
        w = image.getWidth();
        h = image.getHeight();
        f = new Frame("SebInformatique");
        f.add(this);
        f.setUndecorated(true);
        f.setSize(getLargeur(), getHauteur());
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        f.setLocation((screenSize.width - getLargeur()) / 2, (screenSize.height - getHauteur()) / 2);
        f.setVisible(true);

        AtomicInteger resul = new AtomicInteger(0);
        timer = new Timer(1000, (e) -> {
          resul.getAndIncrement();
          if (resul.get() == 2) {
            timer.stop();
            disposeFrame();
          }
        });
        timer.start();
      }
    } else {
      throw new RuntimeException("Missing resources file. Check resources dir in bin directory!");
    }
  }

  @Override
  public void paintComponent(Graphics g) {
    super.paintComponent(g);
    g.drawImage(image, 0, 0, w, h, null);
  }

  private int getHauteur() {
    return h;
  }

  private int getLargeur() {
    return w;
  }

  private void disposeFrame() {
    f.dispose();
  }

  public boolean isRunning() {
    return timer.isRunning();
  }
}
