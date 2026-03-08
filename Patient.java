

package project6;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Patient {

	public static void seeMyDetails(Connection con, Scanner scn, int patId) {
		try {
			String query = "SELECT p_id, p_name, disease, p2.d_id, p1.d_name, p1.d_spec, p1.h_id "
					+ "FROM project6_3 p2 LEFT JOIN project6_2 p1 ON p2.d_id=p1.d_id WHERE p2.p_id=?";
			PreparedStatement stat = con.prepareStatement(query);
			stat.setInt(1, patId);
			ResultSet rs = stat.executeQuery();

			if (rs.next()) {
				System.out.printf("%-12s %-20s %-20s %-12s %-20s %-20s %-12s\n", "PATIENT_ID", "PATIENT_NAME",
						"DISEASE", "DOCTOR_ID", "DOCTOR_NAME", "SPECIALIZATION", "HOSPITAL_ID");
				System.out.println(
						"----------------------------------------------------------------------------------------------------------------------");
				do {
					int pids = rs.getInt(1);
					String pnames = rs.getString(2);
					String disease = rs.getString(3);
					int dids = rs.getInt(4);
					String dnames = rs.getString(5);
					String dspecs = rs.getString(6);
					int hids = rs.getInt(7);
					System.out.printf("%-12s %-20s %-20s %-12s %-20s %-20s %-12s\n", pids, pnames, disease, dids,
							dnames, dspecs, hids);
					System.out.println(
							"---------------------------------------------------------------------------------------------------------------------");
				} while (rs.next());
			} else {
				System.out.println("No Data Found...");
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	public static void updatePat(Connection con, Scanner scn, int patId) {
		try {

			System.out.print("\nEnter updated name: ");
			String newPatName = scn.nextLine();

			String nquery = "UPDATE project6_3 SET p_name=? WHERE p_id=?";
			PreparedStatement nstat = con.prepareStatement(nquery);
			nstat.setString(1, newPatName);
			nstat.setInt(2, patId);
			int nrs = nstat.executeUpdate();

			if (nrs != 0) {
				System.out.println("\nPatient name updated successfully");
			} else {
				System.err.println("\nError updating patient name");
				System.err.flush();
			}
		} catch (

		InputMismatchException e) {
			System.err.println("\nYou have entered wrong input type!\nPlease check the input type!!");
			System.err.flush();
			scn.nextLine();
		} catch (SQLIntegrityConstraintViolationException e) {
			System.err.println("\nYou have entered a duplicate entry.\nPlease enter an unique entry");
			System.err.flush();
		} catch (SQLException e) {
			e.printStackTrace();
		}

	}

	public static int pullDocId(Connection con, Scanner scn, int patId) {
//		This method gets the id from the doctor table and returns the doctor id
		try {
			String query = "SELECT d_id FROM project6_3 WHERE p_id=?";
			PreparedStatement stat = con.prepareStatement(query);
			stat.setInt(1, patId);

			ResultSet rs = stat.executeQuery();

			if (rs.next()) {
				return rs.getInt("d_id");
			} else {
				return 0;
			}
		} catch (SQLException e) {
			e.printStackTrace();
			return 0;
		}
	}

	public static void seeDocDetails(Connection con, Scanner scn, int patId) {
		try {

			int docId = pullDocId(con, scn, patId);
			if (docId != 0) {
				String query = "SELECT d_id, d_name, d_spec, p2.h_id, p1.h_name, p1.h_loc "
						+ "FROM project6_2 p2 LEFT JOIN project6_1 p1 ON p2.h_id=p1.h_id WHERE p2.d_id=?";
				PreparedStatement stat = con.prepareStatement(query);
				stat.setInt(1, docId);
				ResultSet rs = stat.executeQuery();

				if (rs.next()) {
					System.out.printf("%-12s %-20s %-20s %-12s %-20s %-20s\n", "DOCTOR_ID", "DOCTOR_NAME",
							"SPECIALIZATION", "HOSPITAL_ID", "HOSPITAL_NAME", "LOCATION");
					System.out.println(
							"--------------------------------------------------------------------------------------------------------");
					do {
						int dids = rs.getInt(1);
						String dnames = rs.getString(2);
						String dspecs = rs.getString(3);
						int hids = rs.getInt(4);
						String hnames = rs.getString(5);
						String hlocs = rs.getString(6);
						System.out.printf("%-12s %-20s %-20s %-12s %-20s %-20s\n", dids, dnames, dspecs, hids, hnames,
								hlocs);
						System.out.println(
								"--------------------------------------------------------------------------------------------------------");
					} while (rs.next());
				} else {
					System.out.println("No Data Found...");
				}
			} else {
				System.err.println("No doctor has attended you yet.\nPlease wait until a doctor attends you.");
				System.err.flush();
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

//	
//	
//	
//	
//	

	public static void ask(Connection con, Scanner scn, int patId) {

		try {
			boolean run = true;
			while (run) {
				System.out.println("\n\n\n========== Welcome to Patient Dashboard ==========");
				System.out.println("Here, you can\n\t1. See my details\n\t2. Update my name\n\t"
						+ "3. See my doctor\n\n\t4. Exit");
				System.out.print("Please select any one(1-4): ");
				int choise = scn.nextInt();
				scn.nextLine();

				switch (choise) {
				case 1:
					System.out.println("\n\n\nSee my details");
					System.out.println("-------------------");
					System.out.println("\n");
					seeMyDetails(con, scn, patId);
					break;

				case 2:
					System.out.println("\n\n\nUpdate my name");
					System.out.println("-------------------");
					System.out.println("\n");
					updatePat(con, scn, patId);
					break;

				case 3:
					System.out.println("\n\n\nSee my doctor");
					System.out.println("-------------------");
					System.out.println("\n");
					seeDocDetails(con, scn, patId);
					break;

				case 4:
					System.out.println("\n\n\nEXITTING...");
					System.out.println(
							"\n\n-----------------------------------THANKYOU-----------------------------------");
					run = false;
					break;

				default:
					System.out.println("\nPlease enter a valid choise!!!");
				}
			}
		} catch (InputMismatchException e) {
			System.err.println("\nYou have entered wrong input type!\nPlease check the input type!!");
			System.err.flush();
			scn.nextLine();
			ask(con, scn, patId);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public static void main(Connection con, Scanner scn, int patId) {
		try {
			ask(con, scn, patId);
			con.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

}
