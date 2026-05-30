package ejemplo.ventanasproyect;


import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import java.awt.Font;

public class calculadora {

	static String salida = "0";
	static String valorProcess1 = "";
	static String valorProcess2 = "";
	static String operador = "";
	static int limpiar = 0;
	static String resultados = "";
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		
		JFrame ventanaCalc = new JFrame();
		ventanaCalc.setTitle("Calculadora Básica");
		ventanaCalc.setSize(350, 500);
		ventanaCalc.setLayout(null);
		ventanaCalc.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		ventanaCalc.setLocationRelativeTo(null);
		ventanaCalc.setVisible(true);



		JPanel panelCalc = new JPanel();
		panelCalc.setLayout(null);
		panelCalc.setBounds(20, 20, 290, 420);
		panelCalc.setBackground(new Color(240,240,240));
		ventanaCalc.add(panelCalc);



		JPanel panelProcess = new JPanel();
		panelProcess.setLayout(null);
		panelProcess.setBounds(20, 20, 250, 50);
		panelProcess.setBackground(Color.WHITE);
		panelCalc.add(panelProcess);


		JLabel etiquetaProcess = new JLabel(salida);
		etiquetaProcess.setBounds(10, 10, 200, 25);
		etiquetaProcess.setFont(new Font("Arial", Font.BOLD, 22));
		panelProcess.add(etiquetaProcess);


		// numeros de la caslculadora
		JButton boton0 = new JButton("0");
		boton0.setBounds(85, 285, 55, 55);
		boton0.setBackground(new Color(215,220,220));
		boton0.setForeground(Color.BLACK);
		panelCalc.add(boton0);

		JButton boton1 = new JButton("1");
		boton1.setBounds(20, 220, 55, 55);
		boton1.setBackground(new Color(215,220,220));
		boton1.setForeground(Color.BLACK);
		panelCalc.add(boton1);

		JButton boton2 = new JButton("2");
		boton2.setBounds(85, 220, 55, 55);
		boton2.setBackground(new Color(215,220,220));
		boton2.setForeground(Color.BLACK);
		panelCalc.add(boton2);
		
		JButton boton3 = new JButton("3");
		boton3.setBounds(150, 220, 55, 55);
		boton3.setBackground(new Color(215,220,220));
		boton3.setForeground(Color.BLACK);
		panelCalc.add(boton3);

		JButton boton4 = new JButton("4");
		boton4.setBounds(20, 155, 55, 55);
		boton4.setBackground(new Color(215,220,220));
		boton4.setForeground(Color.BLACK);
		panelCalc.add(boton4);

		JButton boton5 = new JButton("5");
		boton5.setBounds(85, 155, 55, 55);
		boton5.setBackground(new Color(215,220,220));
		boton5.setForeground(Color.BLACK);
		panelCalc.add(boton5);

		JButton boton6 = new JButton("6");
		boton6.setBounds(150, 155, 55, 55);
		boton6.setBackground(new Color(215,220,220));
		boton6.setForeground(Color.BLACK);
		panelCalc.add(boton6);

		JButton boton7 = new JButton("7");
		boton7.setBounds(20, 90, 55, 55);
		boton7.setBackground(new Color(215,220,220));
		boton7.setForeground(Color.BLACK);
		panelCalc.add(boton7);

		JButton boton8 = new JButton("8");
		boton8.setBounds(85, 90, 55, 55);
		boton8.setBackground(new Color(215,220,220));
		boton8.setForeground(Color.BLACK);
		panelCalc.add(boton8);

		JButton boton9 = new JButton("9");
		boton9.setBounds(150, 90, 55, 55);
		boton9.setBackground(new Color(215,220,220));
		boton9.setForeground(Color.BLACK);
		panelCalc.add(boton9);

		// operadores
		JButton botonMas = new JButton("+");
		botonMas.setBounds(215, 220, 55, 55);
		botonMas.setBackground(new Color(200,230,225));
		botonMas.setForeground(Color.BLACK);
		panelCalc.add(botonMas);
		
		JButton botonMenos = new JButton("−");
		botonMenos.setBounds(215, 155, 55, 55);
		botonMenos.setBackground(new Color(200,230,225));
		botonMenos.setForeground(Color.BLACK);
		panelCalc.add(botonMenos);
		
		JButton botonX = new JButton("×");
		botonX.setBounds(215, 90, 55, 55);
		botonX.setBackground(new Color(200,230,225));
		botonX.setForeground(Color.BLACK);
		panelCalc.add(botonX);
		
		JButton botonDivicion = new JButton("/");
		botonDivicion.setBounds(85, 350, 55, 55);
		botonDivicion.setBackground(new Color(200,230,225));
		botonDivicion.setForeground(Color.BLACK);
		panelCalc.add(botonDivicion);

		
		
		// caracteres especiales/iniciadores
		
		JButton botonPunto = new JButton(".");
		botonPunto.setBounds(20, 285, 55, 55);
		botonPunto.setBackground(new Color(215,220,220));
		botonPunto.setForeground(Color.BLACK);
		panelCalc.add(botonPunto);
		
		JButton botonBorrar = new JButton("⌫");
		botonBorrar.setBounds(150, 285, 55, 55);
		botonBorrar.setBackground(new Color(215,220,220));
		botonBorrar.setForeground(Color.BLACK);
		panelCalc.add(botonBorrar);
		
		JButton botonIgual = new JButton("=");
		botonIgual.setBounds(215, 285, 55, 55);
		botonIgual.setBackground(new Color(70,100,130));
		botonIgual.setForeground(Color.WHITE);
		panelCalc.add(botonIgual);

		//numeros
		boton0.addActionListener(new ActionListener() {

		    @Override
		    public void actionPerformed(ActionEvent e) {
		    	if (limpiar == 1) {
			        operador = "";
			        valorProcess1 = "";
			        valorProcess2 = "";
			        salida = "";
			        limpiar = 0;
		        	etiquetaProcess.setText(salida);

		    	}
		    	
		        if(salida == "0") {

		        	salida = "0";
		            etiquetaProcess.setText(salida);

		        }else {
		        	salida = salida + "0";
		        	etiquetaProcess.setText(salida);
		        }
		        if (operador.equals("+") || operador.equals("-") || operador.equals("*") || operador.equals("/") ) {
		        	valorProcess2 = valorProcess2 + "0";
		        }else if (salida.equals("0")){
		        	valorProcess1 = "0";
		        }else {
		        	valorProcess1 = valorProcess1 + "0";
		        }
		    }
		});
		
		boton1.addActionListener(new ActionListener() {

		    @Override
		    public void actionPerformed(ActionEvent e) {
		    	if (limpiar == 1) {
			        operador = "";
			        valorProcess1 = "";
			        valorProcess2 = "";
			        salida = "";
			        limpiar = 0;
		        	etiquetaProcess.setText(salida);

		    	}
		    	
		        if(salida.equals("0")) {
		            salida = "1";
		            etiquetaProcess.setText(salida);

		        }else {
		            salida = salida + "1";
		            etiquetaProcess.setText(salida);
		        }

		        if (operador.equals("+") || operador.equals("-") || operador.equals("×") || operador.equals("/")) {
		            valorProcess2 = valorProcess2 + "1";

		        }else if (salida.equals("1")){
		            valorProcess1 = "1";

		        }else {
		            valorProcess1 = valorProcess1 + "1";
		        }
		    }
		});

		boton2.addActionListener(new ActionListener() {

		    @Override
		    public void actionPerformed(ActionEvent e) {
		    	if (limpiar == 1) {
			        operador = "";
			        valorProcess1 = "";
			        valorProcess2 = "";
			        salida = "";
			        limpiar = 0;
		        	etiquetaProcess.setText(salida);

		    	}
		    	
		        if(salida.equals("0")) {
		            salida = "2";
		            etiquetaProcess.setText(salida);

		        }else {
		            salida = salida + "2";
		            etiquetaProcess.setText(salida);
		        }

		        if (operador.equals("+") || operador.equals("-") || operador.equals("×") || operador.equals("/")) {
		            valorProcess2 = valorProcess2 + "2";

		        }else if (salida.equals("2")){
		            valorProcess1 = "2";

		        }else {
		            valorProcess1 = valorProcess1 + "2";
		        }
		    }
		});

		boton3.addActionListener(new ActionListener() {

		    @Override
		    public void actionPerformed(ActionEvent e) {
		    	if (limpiar == 1) {
			        operador = "";
			        valorProcess1 = "";
			        valorProcess2 = "";
			        salida = "";
			        limpiar = 0;
		        	etiquetaProcess.setText(salida);

		    	}
		    	
		        if(salida.equals("0")) {
		            salida = "3";
		            etiquetaProcess.setText(salida);

		        }else {
		            salida = salida + "3";
		            etiquetaProcess.setText(salida);
		        }

		        if (operador.equals("+") || operador.equals("-") || operador.equals("×") || operador.equals("/")) {
		            valorProcess2 = valorProcess2 + "3";

		        }else if (salida.equals("3")){
		            valorProcess1 = "3";

		        }else {
		            valorProcess1 = valorProcess1 + "3";
		        }
		    }
		});

		boton4.addActionListener(new ActionListener() {

		    @Override
		    public void actionPerformed(ActionEvent e) {
		    	if (limpiar == 1) {
			        operador = "";
			        valorProcess1 = "";
			        valorProcess2 = "";
			        salida = "";
			        limpiar = 0;
		        	etiquetaProcess.setText(salida);

		    	}
		    	
		        if(salida.equals("0")) {
		            salida = "4";
		            etiquetaProcess.setText(salida);

		        }else {
		            salida = salida + "4";
		            etiquetaProcess.setText(salida);
		        }

		        if (operador.equals("+") || operador.equals("-") || operador.equals("×") || operador.equals("/")) {
		            valorProcess2 = valorProcess2 + "4";

		        }else if (salida.equals("4")){
		            valorProcess1 = "4";

		        }else {
		            valorProcess1 = valorProcess1 + "4";
		        }
		    }
		});

		boton5.addActionListener(new ActionListener() {

		    @Override
		    public void actionPerformed(ActionEvent e) {
		    	if (limpiar == 1) {
			        operador = "";
			        valorProcess1 = "";
			        valorProcess2 = "";
			        salida = "";
			        limpiar = 0;
		        	etiquetaProcess.setText(salida);

		    	}
		    	
		        if(salida.equals("0")) {
		            salida = "5";
		            etiquetaProcess.setText(salida);

		        }else {
		            salida = salida + "5";
		            etiquetaProcess.setText(salida);
		        }

		        if (operador.equals("+") || operador.equals("-") || operador.equals("×") || operador.equals("/")) {
		            valorProcess2 = valorProcess2 + "5";

		        }else if (salida.equals("5")){
		            valorProcess1 = "5";

		        }else {
		            valorProcess1 = valorProcess1 + "5";
		        }
		    }
		});

		boton6.addActionListener(new ActionListener() {

		    @Override
		    public void actionPerformed(ActionEvent e) {
		    	if (limpiar == 1) {
			        operador = "";
			        valorProcess1 = "";
			        valorProcess2 = "";
			        salida = "";
			        limpiar = 0;
		        	etiquetaProcess.setText(salida);

		    	}
		    	
		        if(salida.equals("0")) {
		            salida = "6";
		            etiquetaProcess.setText(salida);

		        }else {
		            salida = salida + "6";
		            etiquetaProcess.setText(salida);
		        }

		        if (operador.equals("+") || operador.equals("-") || operador.equals("×") || operador.equals("/")) {
		            valorProcess2 = valorProcess2 + "6";

		        }else if (salida.equals("6")){
		            valorProcess1 = "6";

		        }else {
		            valorProcess1 = valorProcess1 + "6";
		        }
		    }
		});

		boton7.addActionListener(new ActionListener() {

		    @Override
		    public void actionPerformed(ActionEvent e) {
		    	if (limpiar == 1) {
			        operador = "";
			        valorProcess1 = "";
			        valorProcess2 = "";
			        salida = "";
			        limpiar = 0;
		        	etiquetaProcess.setText(salida);

		    	}
		    	
		        if(salida.equals("0")) {
		            salida = "7";
		            etiquetaProcess.setText(salida);

		        }else {
		            salida = salida + "7";
		            etiquetaProcess.setText(salida);
		        }

		        if (operador.equals("+") || operador.equals("-") || operador.equals("×") || operador.equals("/")) {
		            valorProcess2 = valorProcess2 + "7";

		        }else if (salida.equals("7")){
		            valorProcess1 = "7";

		        }else {
		            valorProcess1 = valorProcess1 + "7";
		        }
		    }
		});

		boton8.addActionListener(new ActionListener() {

		    @Override
		    public void actionPerformed(ActionEvent e) {
		    	if (limpiar == 1) {
			        operador = "";
			        valorProcess1 = "";
			        valorProcess2 = "";
			        salida = "";
			        limpiar = 0;
		        	etiquetaProcess.setText(salida);

		    	}
		    	
		        if(salida.equals("0")) {
		            salida = "8";
		            etiquetaProcess.setText(salida);

		        }else {
		            salida = salida + "8";
		            etiquetaProcess.setText(salida);
		        }

		        if (operador.equals("+") || operador.equals("-") || operador.equals("×") || operador.equals("/")) {
		            valorProcess2 = valorProcess2 + "8";

		        }else if (salida.equals("8")){
		            valorProcess1 = "8";

		        }else {
		            valorProcess1 = valorProcess1 + "8";
		        }
		    }
		});

		boton9.addActionListener(new ActionListener() {

		    @Override
		    public void actionPerformed(ActionEvent e) {
		    	if (limpiar == 1) {
			        operador = "";
			        valorProcess1 = "";
			        valorProcess2 = "";
			        salida = "";
			        limpiar = 0;
		        	etiquetaProcess.setText(salida);

		    	}
		    	
		        if(salida.equals("0")) {
		            salida = "9";
		            etiquetaProcess.setText(salida);

		        }else {
		            salida = salida + "9";
		            etiquetaProcess.setText(salida);
		        }

		        if (operador.equals("+") || operador.equals("-") || operador.equals("×") || operador.equals("/")) {
		            valorProcess2 = valorProcess2 + "9";

		        }else if (salida.equals("9")){
		            valorProcess1 = "9";

		        }else {
		            valorProcess1 = valorProcess1 + "9";
		        }
		    }
		});
		//carecteres especiales/inicializadores
		botonBorrar.addActionListener(new ActionListener() {

		    @Override
		    public void actionPerformed(ActionEvent e) {
		    	if (limpiar == 1) {
			        operador = "";
			        valorProcess1 = "0";
			        valorProcess2 = "";
			        salida = "0";
			        limpiar = 0;
		        	etiquetaProcess.setText(salida);

		    	}
		    	
		        if (salida.length() == 1) {
		            salida = "0";
		            etiquetaProcess.setText(salida);
			        operador = "";
			        valorProcess1 = "";
			        valorProcess2 = "";
		            
		        }else {
		            salida = salida.substring(0, salida.length() - 1);
		            etiquetaProcess.setText(salida);
		        }
		        
		        if (operador.equals("+") || operador.equals("-") || operador.equals("×") || operador.equals("/")) {
		            if (valorProcess2.length() > 0) {
		                valorProcess2 = valorProcess2.substring(0, valorProcess2.length() - 1);
		            }

		        }else {
		            if (valorProcess1.length() > 0) {
		                valorProcess1 = valorProcess1.substring(0, valorProcess1.length() - 1);
		            }
		        }
		    }
		});

		botonPunto.addActionListener(new ActionListener() {

		    @Override
		    public void actionPerformed(ActionEvent e) {
		    	if (limpiar == 1) {
			        operador = "";
			        valorProcess1 = "0";
			        valorProcess2 = "";
			        salida = "0";
			        limpiar = 0;
		        	etiquetaProcess.setText(salida);

		    	}
		        if (
		            (operador.equals("+") || operador.equals("-") || operador.equals("×") || operador.equals("/"))
		            && !valorProcess2.contains(".") && !valorProcess2.equals("")) {

		            valorProcess2 = valorProcess2 + ".";
		            salida = salida + ".";
		            etiquetaProcess.setText(salida);

		        }else if (
		            !valorProcess1.contains(".") ){
		        	valorProcess1 = "0";
		            valorProcess1 = valorProcess1 + ".";
		            salida = salida + ".";
		            etiquetaProcess.setText(salida);

		        }else {JOptionPane.showMessageDialog(null, "-__-");
		        }
		    }
		});
		
		// operadores
		botonMas.addActionListener(new ActionListener() {

		    @Override
		    public void actionPerformed(ActionEvent e) {
		    	if (limpiar == 1) {
			        operador = "";
			        valorProcess1 = resultados;
			        valorProcess2 = "";
			        salida = resultados;
			        limpiar = 0;
		        	etiquetaProcess.setText(salida);
		    	}
		        if (operador.equals("+") || operador.equals("-") ||  operador.equals("×") || operador.equals("/")) {
		            JOptionPane.showMessageDialog(null,"-__-");

		        } else {
		            operador = "+";
		            salida = salida + "+";
		            etiquetaProcess.setText(salida);
		        }

		    }
		});
		
		botonMenos.addActionListener(new ActionListener() {

		    @Override
		    public void actionPerformed(ActionEvent e) {
		    	if (limpiar == 1) {
			        operador = "";
			        valorProcess1 = resultados;
			        valorProcess2 = "";
			        salida = resultados;
			        limpiar = 0;
		        	etiquetaProcess.setText(salida);
		    	}

		        if (operador.equals("+") || operador.equals("-") || operador.equals("×") || operador.equals("/")) {
		            JOptionPane.showMessageDialog(null,"-__-");

		        } else {
		            operador = "-";
		            salida = salida + "-";
		            etiquetaProcess.setText(salida);
		        }

		    }
		});

		botonX.addActionListener(new ActionListener() {
			

		    @Override
		    public void actionPerformed(ActionEvent e) {
		    	if (limpiar == 1) {
			        operador = "";
			        valorProcess1 = resultados;
			        valorProcess2 = "";
			        salida = resultados;
			        limpiar = 0;
		        	etiquetaProcess.setText(salida);
		    	}
		    	
		        if (operador.equals("+") || operador.equals("-") || operador.equals("×") || operador.equals("/")) {
		            JOptionPane.showMessageDialog(null,"-__-");

		        } else {
		            operador = "×";
		            salida = salida + "×";
		            etiquetaProcess.setText(salida);
		        }

		    }
		});

		botonDivicion.addActionListener(new ActionListener() {

		    @Override
		    public void actionPerformed(ActionEvent e) {
		    	if (limpiar == 1) {
			        operador = "";
			        valorProcess1 = resultados;
			        valorProcess2 = "";
			        salida = resultados;
			        limpiar = 0;
		        	etiquetaProcess.setText(salida);
		    	}

		        if (operador.equals("+") || operador.equals("-") || operador.equals("×") || operador.equals("/")) {
		            JOptionPane.showMessageDialog(null,"-__-");

		        } else {
		            operador = "/";
		            salida = salida + "/";
		            etiquetaProcess.setText(salida);
		        }

		    }
		});
		//resultado
		botonIgual.addActionListener(new ActionListener() {

		    @Override
		    public void actionPerformed(ActionEvent e) {
		    	if (limpiar == 1) {
			        operador = "";
			        valorProcess1 = "0";
			        valorProcess2 = "";
			        salida = "0";
			        limpiar = 0;
		        	etiquetaProcess.setText(salida);
		    		JOptionPane.showMessageDialog(null, "stuped");
		    	}
		    	if (valorProcess1.isEmpty() || valorProcess2.isEmpty()) {
		    		JOptionPane.showMessageDialog(null, "Error: Campos vacíos");
		            return;
		            
		    	}

		        float valor1 = Float.parseFloat(valorProcess1);
		        float valor2 = Float.parseFloat(valorProcess2);
		        float resultado = 0;

		        if (operador.equals("+")) {
		            resultado = valor1 + valor2;
		        }

		        else if (operador.equals("-")) {
		            resultado = valor1 - valor2;
		        }

		        else if (operador.equals("×")) {
		            resultado = valor1 * valor2;
		        }

		        else if (operador.equals("/")) {
		            if (valor2 != 0) {
		                resultado = valor1 / valor2;
		            } else {
		                etiquetaProcess.setText("Error: división por 0");
		                return;
		            }
		        }

		        salida = String.valueOf(resultado);
		        resultados = String.valueOf(resultado);
		        etiquetaProcess.setText(salida);

		        operador = "";
		        valorProcess1 = "";
		        valorProcess2 = "";
		        limpiar = 1;
		        
		    }
		});
		

	}

}
