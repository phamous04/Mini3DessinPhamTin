package dessin2D;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.geom.Ellipse2D;
import java.awt.geom.Line2D;
import java.awt.geom.Path2D;

import javax.swing.JPanel;

public class CercleCool extends JPanel {

	private Ellipse2D.Double cercle1, cercle2;
	private Line2D.Double ligneRouge;
	private Path2D.Double triangle;

	private double diametreCercle1 = 80;
	private double diametreCercle2 = diametreCercle1 * 0.75;
	private double largeurTrait = 5;
	private boolean traitVoulu = true;
	private boolean couleurVoulu = true;

	/**
	 * Create the panel.
	 */
	public CercleCool() {

		setBackground(Color.black); // arriere-plan
		setPreferredSize(new Dimension(180, 120));
		setLayout(null);

	}

	private Path2D.Double creerTriangleCentre() {

		Path2D.Double triangle = new Path2D.Double();
		double s1x = getWidth() / 2.0;
		double s1y = getHeight() / 2.0 - diametreCercle1 / 2.0;

		double s2x = getWidth() / 2.0 - diametreCercle1 / 2.0;
		double s2y = getHeight() / 2.0 + diametreCercle1 / 2.0;

		double s3x = getWidth() / 2.0 + diametreCercle1 / 2.0;
		double s3y = getHeight() / 2.0 + diametreCercle1 / 2.0;

		triangle.moveTo(s1x, s1y);
		triangle.lineTo(s2x, s2y);
		triangle.lineTo(s3x, s3y);
		triangle.closePath();

		return (triangle);

	}

	@Override
	public void paintComponent(Graphics g) {	
		super.paintComponent( g ); 
		Graphics2D  g2d = (Graphics2D) g;


		cercle1 = new Ellipse2D.Double((getWidth()/2) - (diametreCercle1 / 2), (getHeight()/2) - (diametreCercle1 / 2), diametreCercle1, diametreCercle1);
		if(couleurVoulu) {
			g2d.setColor(Color.blue); 	
			g2d.fill(cercle1);
		} else {
			g2d.setColor(Color.green); 	
			g2d.fill(cercle1);
		}


		cercle2 = new Ellipse2D.Double((getWidth()/2) - (diametreCercle2 / 2), (getHeight()/2) - (diametreCercle2 / 2), diametreCercle2, diametreCercle2);

		g2d.setColor(Color.yellow);	
		g2d.setStroke( new BasicStroke((float) largeurTrait));
		g2d.draw(cercle2);

		//avec l'antialiasing (anticrenelage)
		g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
		g2d.draw(cercle2);


		if(traitVoulu) {
			ligneRouge = new Line2D.Double(getWidth()/2 - diametreCercle2/2, getHeight()/2, getWidth()/2 + diametreCercle2/2, getHeight()/2);

			g2d.setColor(Color.red);
			g2d.setStroke(new BasicStroke((float) largeurTrait));
			g2d.draw(ligneRouge);

			//avec l'antialiasing (anticrenelage)
			g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
			g2d.fill(ligneRouge);
		}
		
		triangle = new Path2D.Double();
		g2d.setColor(Color.magenta);
		g2d.draw(triangle);

	}

	public void setDiametre(double diametre) {
		this.diametreCercle1 = diametre;
		this.diametreCercle2 = this.diametreCercle1 * 0.75;
		repaint();
	}

	public void setTraitVoulu(boolean voulu) {
		this.traitVoulu = voulu;
		repaint();
	}

	public void setCouleur(boolean couleur) {
		this.couleurVoulu = couleur;
		repaint();
	}

}
