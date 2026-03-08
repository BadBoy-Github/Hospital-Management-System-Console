

package project6;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Doctor {

	public static void seeMyDetails(Connection con, Scanner scn, int docId) {
		try {
			String query = "SELECT d_id, d_name, d_spec, p2.h_id, p1.h_name, p1.h_loc "
					+ "FROM project6_2 p2 LEFT JOIN project6_1 p1 ON p2.h_id=p1.h_id WHERE p2.d_id=?";
			PreparedStatement stat = con.prepareStatement(query);
			stat.setInt(1, docId);
			ResultSet rs = stat.executeQuery();

			if (rs.next()) {
				System.out.printf("%-12s %-20s %-20s %-12s %-20s %-20s\n", "DOCTOR_ID", "DOCTOR_NAME", "SPECIALIZATION",
						"HOSPITAL_ID", "HOSPITAL_NAME", "LOCATION");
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
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	public static void updateDoc(Connection con, Scanner scn, int docId) {
		try {

			System.out.println(
					"Wnat do you want to update?\n\t1. Update my name\n\t2. Update my specialization\n\t3. Go back");
			System.out.print("Please choose any one option(1,2,3): ");
			int choise = scn.nextInt();
			scn.nextLine();

			switch (choise) {
			case 1:
				System.out.print("\nEnter updated name: ");
				String newDocName = scn.nextLine();

				String nquery = "UPDATE project6_2 SET d_name=? WHERE d_id=?";
				PreparedStatement nstat = con.prepareStatement(nquery);
				nstat.setString(1, newDocName);
				nstat.setInt(2, docId);
				int nrs = nstat.executeUpdate();

				if (nrs != 0) {
					System.out.println("\nDoctor name updated successfully");
				} else {
					System.err.println("\nError updating doctor name");
					System.err.flush();
				}
				break;

			case 2:
				System.out.print("\nEnter new specialization: ");
				String newDocSpec = scn.nextLine();

				String lquery = "UPDATE project6_2 SET d_spec=? WHERE d_id=?";
				PreparedStatement lstat = con.prepareStatement(lquery);
				lstat.setString(1, newDocSpec);
				lstat.setInt(2, docId);
				int lrs = lstat.executeUpdate();

				if (lrs != 0) {
					System.out.println("\nDoctor specialization updated successfully");
				} else {
					System.err.println("\nError updating doctor specialization");
					System.err.flush();
				}
				break;

			case 3:
				return;

			default:
				System.err.println("\n\nInvalid Input.");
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

	public static void seeAllDoc(Connection con, Scanner scn) {
		try {
			String query = "SELECT d_id, d_name, d_spec, p2.h_id, p1.h_name, p1.h_loc FROM project6_2 p2 LEFT JOIN project6_1 p1 ON p2.h_id=p1.h_id";
			PreparedStatement stat = con.prepareStatement(query);

			ResultSet rs = stat.executeQuery();

			if (rs.next()) {
				System.out.printf("%-12s %-20s %-20s %-12s %-20s %-20s\n", "DOCTOR_ID", "DOCTOR_NAME", "SPECIALIZATION",
						"HOSPITAL_ID", "HOSPITAL_NAME", "LOCATION");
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
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	public static int pullHosId(Connection con, Scanner scn, int docId) {
//		This method gets the id from the doctor table and returns the hospital id
		try {
			String query = "SELECT h_id FROM project6_2 WHERE d_id=?";
			PreparedStatement stat = con.prepareStatement(query);
			stat.setInt(1, docId);

			ResultSet rs = stat.executeQuery();

			if (rs.next()) {
				return rs.getInt("h_id");
			} else {
				return 0;
			}
		} catch (SQLException e) {
			e.printStackTrace();
			return 0;
		}
	}

	public static void seeHospDoc(Connection con, Scanner scn, int docId) {
		try {
			String query = "SELECT d_id, d_name, d_spec, p2.h_id, p1.h_name, p1.h_loc FROM project6_2 p2 JOIN project6_1 p1 ON p2.h_id=p1.h_id WHERE p2.h_id=?";
			PreparedStatement stat = con.prepareStatement(query);
			int hospId = pullHosId(con, scn, docId);
			stat.setInt(1, hospId);
			ResultSet rs = stat.executeQuery();

			if (rs.next()) {
				System.out.printf("%-12s %-20s %-20s %-12s %-20s %-20s\n", "DOCTOR_ID", "DOCTOR_NAME", "SPECIALIZATION",
						"HOSPITAL_ID", "HOSPITAL_NAME", "LOCATION");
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
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	public static String pullDocSpec(Connection con, Scanner scn, int docId) {
//		This method gets the id from the doctor table and returns the doctor specialization
		try {
			String query = "SELECT d_spec FROM project6_2 WHERE d_id=?";
			PreparedStatement stat = con.prepareStatement(query);
			stat.setInt(1, docId);

			ResultSet rs = stat.executeQuery();

			if (rs.next()) {
				return rs.getString("d_spec");
			} else {
				return null;
			}
		} catch (SQLException e) {
			e.printStackTrace();
			return null;
		}
	}

	public static void seeSpecDoc(Connection con, Scanner scn, int docId) {
		try {
			String query = "SELECT d_id, d_name, d_spec, p2.h_id, p1.h_name, p1.h_loc "
					+ "FROM project6_2 p2 JOIN project6_1 p1 ON p2.h_id=p1.h_id WHERE p2.d_spec=?";
			PreparedStatement stat = con.prepareStatement(query);
			String spec = pullDocSpec(con, scn, docId);
			stat.setString(1, spec);
			ResultSet rs = stat.executeQuery();

			if (rs.next()) {
				System.out.printf("%-12s %-20s %-20s %-12s %-20s %-20s\n", "DOCTOR_ID", "DOCTOR_NAME", "SPECIALIZATION",
						"HOSPITAL_ID", "HOSPITAL_NAME", "LOCATION");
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
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	public static void seeAllPat(Connection con, Scanner scn) {
		try {
			String query = "SELECT p_id, p_name, disease, p2.d_id, p1.d_name, p1.d_spec, p1.h_id "
					+ "FROM project6_3 p2 LEFT JOIN project6_2 p1 ON p2.d_id=p1.d_id";
			PreparedStatement stat = con.prepareStatement(query);

			ResultSet rs = stat.executeQuery();

			if (rs.next()) {
				System.out.printf("%-12s %-20s %-20s %-12s %-20s %-20s %-12s\n", "PATIENT_ID", "PATIENT_NAME",
						"DISEASE", "DOCTOR_ID", "DOCTOR_NAME", "SPECIALIZATION", "HOSPITAL_ID");
				System.out.println(
						"----------------------------------------------------------------------------------------------------------------------------");
				do {
					int pids = rs.getInt(1);
					String pnames = rs.getString(2);
					String pdis = rs.getString(3);
					int dids = rs.getInt(4);
					String dnames = rs.getString(5);
					String dspecs = rs.getString(6);
					int hids = rs.getInt(7);
					System.out.printf("%-12s %-20s %-20s %-12s %-20s %-20s %-12s\n", pids, pnames, pdis, dids, dnames,
							dspecs, hids);
					System.out.println(
							"----------------------------------------------------------------------------------------------------------------------------");
				} while (rs.next());
			} else {
				System.out.println("No Data Found...");
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	public static void seeUnPat(Connection con, Scanner scn) {
		try {
			String query = "SELECT * FROM project6_3 WHERE d_id IS NULL";
			PreparedStatement stat = con.prepareStatement(query);
			ResultSet rs = stat.executeQuery();

			if (rs.next()) {
				System.out.printf("%-12s %-20s %-20s %-12s\n", "PATIENT_ID", "PATIENT_NAME", "DISEASE", "DOCTOR_ID");
				System.out.println("--------------------------------------------------------------------------------");
				do {
					int ids = rs.getInt(1);
					String names = rs.getString(2);
					String disease = rs.getString(3);
					int dids = rs.getInt(4);
					System.out.printf("%-12s %-20s %-20s %-12s\n", ids, names, disease, dids);
					System.out.println(
							"--------------------------------------------------------------------------------");
				} while (rs.next());
			} else {
				System.out.println("No Data Found...");
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}

	}

	public static boolean checkPatient(Connection con, Scanner scn, int patId) {
		try {
			String query = "SELECT * FROM project6_3 WHERE p_id=?";
			PreparedStatement stat = con.prepareStatement(query);
			stat.setInt(1, patId);
			ResultSet rs = stat.executeQuery();

			if (rs.next()) {
				return true;
			} else {
				return false;
			}
		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}

	public static boolean checkUnattPat(Connection con, Scanner scn, int patId) {
		try {
			String query = "SELECT * FROM project6_3 WHERE p_id=? AND d_id IS NULL";
			PreparedStatement stat = con.prepareStatement(query);
			stat.setInt(1, patId);
			ResultSet rs = stat.executeQuery();

			if (rs.next()) {
				return true;
			} else {
				return false;
			}
		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}

	public static void attFreePat(Connection con, Scanner scn, int docId) {
		try {
			System.out.print("\nEnter ID of the patient to be attended: ");
			int patId = scn.nextInt();
			scn.nextLine();
			boolean isPresent = checkPatient(con, scn, patId);
			boolean isUnPat = checkUnattPat(con, scn, patId);

			if (isPresent) {
				if (isUnPat) {
					System.out.print("Enter the disease of the patient: ");
					String disease = scn.nextLine();
					String nquery = "UPDATE project6_3 SET d_id=?, disease=? WHERE p_id=?";
					PreparedStatement nstat = con.prepareStatement(nquery);
					nstat.setInt(1, docId);
					nstat.setString(2, disease);
					nstat.setInt(3, patId);
					int nrs = nstat.executeUpdate();

					if (nrs != 0) {
						System.out.println("\nPatient attended successfully");
					} else {
						System.err.println("\nError attending patient");
						System.err.flush();
					}
				} else {
					System.err.println(
							"\n\nPatient already attended by other doctor!\\nPlease enter unattended patient id");
					System.err.flush();
				}
			} else {
				System.err.println("\n\nData Not Found!\\nPlease enter a valid patient id");
				System.err.flush();
			}
		} catch (InputMismatchException e) {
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

	public static void updPatDis(Connection con, Scanner scn, int docId) {
		try {
			System.out.print("\nEnter ID of the patient to be updated: ");
			int patId = scn.nextInt();
			scn.nextLine();
			boolean isPresent = checkPatient(con, scn, patId);

			if (isPresent) {
				System.out.print("Enter the updated disease of the patient: ");
				String updDisease = scn.nextLine();
				String nquery = "UPDATE project6_3 SET disease=? WHERE p_id=?";
				PreparedStatement nstat = con.prepareStatement(nquery);
				nstat.setString(1, updDisease);
				nstat.setInt(2, patId);
				int nrs = nstat.executeUpdate();

				if (nrs != 0) {
					System.out.println("\nPatient disease updated successfully");
				} else {
					System.err.println("\nError updating disease of patient");
					System.err.flush();
				}
			} else {
				System.err.println("\n\nData Not Found!\\nPlease enter a valid patient id");
				System.err.flush();
			}
		} catch (InputMismatchException e) {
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

	public static void seeMyPat(Connection con, Scanner scn, int docId) {
		try {
			String query = "SELECT * FROM project6_3 WHERE d_id=?";
			PreparedStatement stat = con.prepareStatement(query);
			stat.setInt(1, docId);
			ResultSet rs = stat.executeQuery();

			if (rs.next()) {
				System.out.printf("%-12s %-20s %-20s %-12s\n", "PATIENT_ID", "PATIENT_NAME", "DISEASE", "DOCTOR_ID");
				System.out.println("--------------------------------------------------------------------------------");
				do {
					int ids = rs.getInt(1);
					String names = rs.getString(2);
					String disease = rs.getString(3);
					int dids = rs.getInt(4);
					System.out.printf("%-12s %-20s %-20s %-12s\n", ids, names, disease, dids);
					System.out.println(
							"--------------------------------------------------------------------------------");
				} while (rs.next());
			} else {
				System.out.println("No Data Found...");
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}

	}

	public static void deletePat(Connection con, Scanner scn, int docId) {
		try {
			System.out.print("\nEnter ID of the patient to be deleted: ");
			int patId = scn.nextInt();
			scn.nextLine();

			boolean isPresent = checkPatient(con, scn, patId);

			if (isPresent) {
				String query = "DELETE FROM project6_3 WHERE p_id=?";
				PreparedStatement stat = con.prepareStatement(query);
				stat.setInt(1, patId);
				int rs = stat.executeUpdate();
				if (rs != 0) {
					System.out.println("\nPatient deleted successfully");
				} else {
					System.err.println("Error deleting patient!!");
					System.err.flush();
				}
			} else {
				System.err.println("\n\nData Not Found!\nPlease enter a valid patient id");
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

	public static void ask(Connection con, Scanner scn, int docId) {

		try {
			boolean run = true;
			while (run) {
				System.out.println("\n\n\n========== Welcome to Doctor Dashboard ==========");
				System.out.println(
						"Here, you can\n\t1. See my details\n\t2. Update my details\n\n\t3. See all doctors\n\t"
								+ "4. See doctors under my hospital\n\t5. See doctors with my speciality\n\n\t"
								+ "6. See all patients\n\t7. See unattended patients\n\t8. Attend a patient \n\t"
								+ "9. See my patients\n\t10. Update disease of patient\n\t11. Delete a patient\n\n\t"
								+ "12. Exit");
				System.out.print("Please select any one(1-10): ");
				int choise = scn.nextInt();
				scn.nextLine();

				switch (choise) {
				case 1:
					System.out.println("\n\n\nSee my details");
					System.out.println("-------------------");
					System.out.println("\n");
					seeMyDetails(con, scn, docId);
					break;

				case 2:
					System.out.println("\n\n\nUpdate my details");
					System.out.println("-------------------");
					System.out.println("\n");
					updateDoc(con, scn, docId);
					break;

				case 3:
					System.out.println("\n\n\nSee all doctors");
					System.out.println("-------------------");
					System.out.println("\n");
					seeAllDoc(con, scn);
					break;

				case 4:
					System.out.println("\n\n\nSee doctors under my hospital");
					System.out.println("-------------------");
					System.out.println("\n");
					seeHospDoc(con, scn, docId);
					break;

				case 5:
					System.out.println("\n\n\nSee doctors with my speciality");
					System.out.println("-------------------");
					System.out.println("\n");
					seeSpecDoc(con, scn, docId);
					break;

				case 6:
					System.out.println("\n\n\nSee all patients");
					System.out.println("-------------------");
					System.out.println("\n");
					seeAllPat(con, scn);
					break;

				case 7:
					System.out.println("\n\n\nSee unattended patients");
					System.out.println("-------------------");
					System.out.println("\n");
					seeUnPat(con, scn);
					break;

				case 8:
					System.out.println("\n\n\nAttend a patient");
					System.out.println("-------------------");
					System.out.println("\n");
					attFreePat(con, scn, docId);
					break;

				case 9:
					System.out.println("\n\n\nSee my patients");
					System.out.println("-------------------");
					System.out.println("\n");
					seeMyPat(con, scn, docId);
					break;

				case 10:
					System.out.println("\n\n\nUpdate disease of patient");
					System.out.println("-------------------");
					System.out.println("\n");
					updPatDis(con, scn, docId);
					break;

				case 11:
					System.out.println("\n\n\nDelete a patient");
					System.out.println("-------------------");
					System.out.println("\n");
					deletePat(con, scn, docId);
					break;

				case 12:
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
			ask(con, scn, docId);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public static void main(Connection con, Scanner scn, int docId) {
		try {
			ask(con, scn, docId);
			con.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

}
