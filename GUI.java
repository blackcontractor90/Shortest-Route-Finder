/**
 * 
 */
package Main;

import Main.AdjacencyList;
import Main.City;
import Main.GUI;
import Main.Graph;


/**
 * ${user}blackcontractor@farid
 */
public class GUI extends javax.swing.JFrame {

    City asajaya = new City("Asajaya", 1);
    City bau = new City("Bau", 1);
    City belaga = new City("Belaga", 1);
    City betong = new City("Betong", 1);
    City bintulu = new City("Bintulu", 1);
    City dalat = new City("Dalat", 1);
    City daro = new City("Daro", 1);
    City julau = new City("Julau", 1);
    City kanowit = new City("Kanowit", 1);
    City kapit = new City("Kapit", 1);
    City kuching = new City("Kuching", 1);
    City lawas = new City("Lawas", 1);
    City limbang = new City("Limbang", 1);
    City lubokantu = new City("Lubok Antu", 1);
    City lundu = new City("Lundu", 1);
    City maradong = new City("Maradong", 1);
    City marudi = new City("Marudi", 1);
    City matu = new City("Matu", 1);
    City miri = new City("Miri", 1);
    City mukah = new City("Mukah", 1);
    City padawan = new City("Padawan", 1);
    City pakan = new City("Pakan", 1);
    City pusa = new City("Pusa", 1);
    City samarahan = new City("Samarahan", 1);
    City saratok = new City("Saratok", 1);
    City sarikei = new City("Sarikei", 1);
    City selangau = new City("Selangau", 1);
    City serian = new City("Serian", 1);
    City sibu = new City("Sibu", 1);
    City simunjan = new City("Simunjan", 1);
    City song = new City("Song", 1);
    City sriaman = new City("Sri Aman", 1);
    City tatau = new City("Tatau", 1);

    
    Graph graph = new Graph();


public GUI() {
    initComponents();
    createGraph();

}
private void createGraph(){
    
    graph.insertEnd(asajaya);
    graph.insertEnd(bau);
    graph.insertEnd(belaga);
    graph.insertEnd(betong);
    graph.insertEnd(bintulu);
    graph.insertEnd(dalat);
    graph.insertEnd(daro);
    graph.insertEnd(julau);
    graph.insertEnd(kanowit);
    graph.insertEnd(kapit);
    graph.insertEnd(kuching);
    graph.insertEnd(lawas);
    graph.insertEnd(limbang);
    graph.insertEnd(lubokantu);
    graph.insertEnd(lundu);
    graph.insertEnd(maradong);
    graph.insertEnd(marudi);
    graph.insertEnd(matu);
    graph.insertEnd(miri);
    graph.insertEnd(mukah);
    graph.insertEnd(padawan);
    graph.insertEnd(pakan);
    graph.insertEnd(pusa);
    graph.insertEnd(samarahan);
    graph.insertEnd(saratok);
    graph.insertEnd(sarikei);
    graph.insertEnd(selangau);
    graph.insertEnd(serian);
    graph.insertEnd(sibu);
    graph.insertEnd(simunjan);
    graph.insertEnd(song);
    graph.insertEnd(sriaman);
    graph.insertEnd(tatau);
    //graph.printCities();
    
    graph.insertEdge(lawas, limbang, 67.4);
    graph.insertEdge(limbang, marudi, 199.2);
    graph.insertEdge(marudi, miri, 35.8);
    graph.insertEdge(miri, bintulu, 201.5);
    graph.insertEdge(bintulu, tatau, 55.7);
    graph.insertEdge(tatau, mukah, 143.4);
    graph.insertEdge(mukah, dalat, 41.2);
    graph.insertEdge(dalat, selangau, 124.6);
    graph.insertEdge(selangau, sibu, 76.1);
    graph.insertEdge(sibu, maradong, 43.0);
    graph.insertEdge(maradong, sarikei, 17.6);
    graph.insertEdge(sarikei, sibu, 57.5);
    graph.insertEdge(sibu, daro, 125.0);
    graph.insertEdge(daro, matu, 27.0);
    graph.insertEdge(matu, dalat, 52.0);
    graph.insertEdge(dalat, julau, 225.3);
    graph.insertEdge(julau, kanowit, 39.1);
    graph.insertEdge(kanowit, song, 57.1);
    graph.insertEdge(song, kapit, 50.7);
    graph.insertEdge(kapit, belaga, 541.0);
    graph.insertEdge(belaga, song, 490.4);
    graph.insertEdge(song, sibu, 86.0);
    graph.insertEdge(sibu, julau, 58.3);
    graph.insertEdge(julau, pakan, 66.8);
    graph.insertEdge(pakan, sarikei, 55.5);
    graph.insertEdge(sarikei, maradong, 17.6);
    graph.insertEdge(maradong, betong, 126.4);
    graph.insertEdge(betong, saratok, 63.5);
    graph.insertEdge(saratok, pusa, 46.1);
    graph.insertEdge(pusa, betong, 55.0);
    graph.insertEdge(betong, saratok, 63.5);
    graph.insertEdge(saratok, pakan, 52.9);
    graph.insertEdge(pakan, betong, 66.8);
    graph.insertEdge(betong, sriaman, 74.6);
    graph.insertEdge(sriaman, lubokantu, 85.8);
    graph.insertEdge(lubokantu, simunjan, 207.3);
    graph.insertEdge(simunjan, samarahan, 82.6);
    graph.insertEdge(samarahan, asajaya, 14.6);
    graph.insertEdge(asajaya, kuching, 35.9);
    graph.insertEdge(kuching, lundu, 82.9);
    graph.insertEdge(lundu, bau, 56.6);
    graph.insertEdge(bau, kuching, 35.3);
    graph.insertEdge(kuching, padawan, 17.7);
    graph.insertEdge(padawan, bau, 35.0);
    graph.insertEdge(bau, serian, 71.2);
    graph.insertEdge(serian, simunjan, 28.6);
    
}

/**
 * This method is called from within the constructor to initialize the form.
 * WARNING: Do NOT modify this code. The content of this method is always
 * regenerated by the Form Editor.
 */
@SuppressWarnings("unchecked")
// <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
private void initComponents() {

    jLabel1 = new javax.swing.JLabel();
    jLabel2 = new javax.swing.JLabel();
    tf_origin = new javax.swing.JTextField();
    tf_destiny = new javax.swing.JTextField();
    jScrollPane1 = new javax.swing.JScrollPane();
    ta_route = new javax.swing.JTextArea();
    jDesktopPane1 = new javax.swing.JDesktopPane();
    bt_search_route = new javax.swing.JButton();
    bt_registered_cities = new javax.swing.JButton();

    setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
    setTitle("Shortest Route");

    jLabel1.setText("Origin:");

    jLabel2.setText("Destination:");

    tf_origin.setToolTipText("Enter the departure city");

    tf_destiny.setToolTipText("Enter the arrival city");

    ta_route.setEditable(false);
    ta_route.setColumns(20);
    ta_route.setFont(new java.awt.Font("Arial", 0, 11)); // NOI18N
    ta_route.setLineWrap(true);
    ta_route.setRows(5);
    ta_route.setWrapStyleWord(true);
    jScrollPane1.setViewportView(ta_route);

    javax.swing.GroupLayout jDesktopPane1Layout = new javax.swing.GroupLayout(jDesktopPane1);
    jDesktopPane1.setLayout(jDesktopPane1Layout);
    jDesktopPane1Layout.setHorizontalGroup(
        jDesktopPane1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGap(0, 0, Short.MAX_VALUE)
    );
    jDesktopPane1Layout.setVerticalGroup(
        jDesktopPane1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGap(0, 196, Short.MAX_VALUE)
    );

    bt_search_route.setText("Search Route");
    bt_search_route.addActionListener(new java.awt.event.ActionListener() {
        public void actionPerformed(java.awt.event.ActionEvent evt) {
            bt_search_routeActionPerformed(evt);
        }
    });

    bt_registered_cities.setText("Registered Cities");
    bt_registered_cities.addActionListener(new java.awt.event.ActionListener() {
        public void actionPerformed(java.awt.event.ActionEvent evt) {
            bt_registered_citiesActionPerformed(evt);
        }
    });

    javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
    getContentPane().setLayout(layout);
    layout.setHorizontalGroup(
        layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(layout.createSequentialGroup()
            .addContainerGap()
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(jLabel1)
                        .addComponent(jLabel2))
                    .addGap(18, 18, 18)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(tf_destiny)
                        .addComponent(tf_origin)
                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                            .addGap(59, 59, 59)
                            .addComponent(bt_registered_cities)
                            .addGap(18, 18, 18)
                            .addComponent(bt_search_route)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 132, Short.MAX_VALUE))))
                .addComponent(jScrollPane1)
                .addComponent(jDesktopPane1))
            .addContainerGap())
    );

    layout.linkSize(javax.swing.SwingConstants.HORIZONTAL, new java.awt.Component[] {bt_registered_cities, bt_search_route});

    layout.setVerticalGroup(
        layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(layout.createSequentialGroup()
            .addGap(18, 18, 18)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                .addComponent(jLabel1)
                .addComponent(tf_origin, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                .addComponent(jLabel2)
                .addComponent(tf_destiny, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                .addComponent(bt_search_route)
                .addComponent(bt_registered_cities))
            .addGap(11, 11, 11)
            .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 176, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
            .addComponent(jDesktopPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addContainerGap(19, Short.MAX_VALUE))
    );

    pack();
}// </editor-fold>//GEN-END:initComponents

private void bt_search_routeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bt_search_routeActionPerformed


    AdjacencyList route;
    String origin = tf_origin.getText();
    String destiny = tf_destiny.getText();

    //    AdjacencyList route;// = new AdjacencyList();
    City _origin = graph.findCityByName(origin);
    City _destiny = graph.findCityByName(destiny);

    route = graph.shortestDistance(_origin, _destiny);
      System.out.println(route.printRoute()); 
      
      ta_route.setText(route.printRoute());


}//GEN-LAST:event_bt_search_routeActionPerformed

private void bt_registered_citiesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bt_registered_citiesActionPerformed
    // TODO add your handling code here:
    ta_route.setText(graph.printCities());
    
}//GEN-LAST:event_bt_registered_citiesActionPerformed

/**
 * @param args the command line arguments
 */
public static void main(String args[]) {
    /* Set the Nimbus look and feel */
    //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
    /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
     * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
     */
    try {
        for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
            if ("Nimbus".equals(info.getName())) {
                javax.swing.UIManager.setLookAndFeel(info.getClassName());
                break;
            }
        }
    } catch (ClassNotFoundException ex) {
        java.util.logging.Logger.getLogger(GUI.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
    } catch (InstantiationException ex) {
        java.util.logging.Logger.getLogger(GUI.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
    } catch (IllegalAccessException ex) {
        java.util.logging.Logger.getLogger(GUI.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
    } catch (javax.swing.UnsupportedLookAndFeelException ex) {
        java.util.logging.Logger.getLogger(GUI.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
    }
    //</editor-fold>

    /* Create and display the form */
    java.awt.EventQueue.invokeLater(new Runnable() {
        public void run() {
            new GUI().setVisible(true);
        }
    });
}

// Variables declaration - do not modify//GEN-BEGIN:variables
private javax.swing.JButton bt_registered_cities;
private javax.swing.JButton bt_search_route;
private javax.swing.JDesktopPane jDesktopPane1;
private javax.swing.JLabel jLabel1;
private javax.swing.JLabel jLabel2;
private javax.swing.JScrollPane jScrollPane1;
private javax.swing.JTextArea ta_route;
private javax.swing.JTextField tf_destiny;
private javax.swing.JTextField tf_origin;
// End of variables declaration//GEN-END:variables
}
