/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.mycompany.medicare;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MediCareTest {

    @Test
    void testRegisterPatient() {

        MediCare.Patient[] patients = new MediCare.Patient[20];
        int[] patientCount = {0};

        boolean result = MediCare.registerPatient(
                patients, patientCount, 1001,"John","Smith",25,"Male","Flu", MediCare.PatientCategory.OUTPATIENT
        );

        assertTrue(result);
        assertEquals(1, patientCount[0]);
        assertEquals(1001, patients[0].patientId);
        assertEquals("John", patients[0].firstName);
        assertEquals("Smith", patients[0].lastName);
    }
    
    @Test
     void testSearchPatient() {

          MediCare.Patient[] patients = new MediCare.Patient[20];
          int[] patientCount = {0};

            MediCare.registerPatient(
                   patients, patientCount, 1001, "John","Smith", 25, "Male", "Flu", MediCare.PatientCategory.OUTPATIENT
            );

            MediCare.Patient result =
                    MediCare.searchPatient(patients, patientCount[0], 1001);

            assertNotNull(result);
            assertEquals(1001, result.patientId);
            assertEquals("John", result.firstName);
            assertEquals("Smith", result.lastName);
        }
     
     @Test
     void testUpdatePatient() {

            MediCare.Patient[] patients = new MediCare.Patient[20];
            int[] patientCount = {0};

            MediCare.registerPatient(
                    patients, patientCount, 1001, "John", "Smith", 25, "Male", "Flu", MediCare.PatientCategory.OUTPATIENT
            );

            boolean result = MediCare.updatePatient(
                    patients, patientCount[0], 1001, "James", "Jones", 30, "Male", "Cold"
            );

            assertTrue(result);
            assertEquals("James", patients[0].firstName);
            assertEquals("Jones", patients[0].lastName);
            assertEquals(30, patients[0].age);
            assertEquals("Cold", patients[0].medCondition);
        }
     
     @Test
     void testDeletePatient() {

        MediCare.Patient[] patients = new MediCare.Patient[20];
        int[] patientCount = {0};

        MediCare.registerPatient(
                patients, patientCount, 1001,"John", "Smith", 25, "Male", "Flu", MediCare.PatientCategory.OUTPATIENT
        );

        boolean result = MediCare.deletePatient(
                patients, patientCount, 1001
        );

        assertTrue(result);
        assertEquals(0, patientCount[0]);
        assertNull(patients[0]);
    }
    
    @Test
    void testAllocateBed() {

        MediCare.Patient[] patients = new MediCare.Patient[20];
        MediCare.Patient[] beds = new MediCare.Patient[20];

        int[] patientCount = {0};

        MediCare.registerPatient(
                patients, patientCount, 1001, "John", "Smith", 25, "Male", "Flu", MediCare.PatientCategory.INPATIENT
        );

        boolean result = MediCare.allocateBed(
                patients,
                patientCount[0],
                beds,
                1001
        );

        assertTrue(result);
        assertNotNull(beds[0]);
        assertEquals(1001, beds[0].patientId);
        assertEquals("John", beds[0].firstName);
    }

    @Test
    void testReleaseBed() {

        MediCare.Patient[] patients = new MediCare.Patient[20];
        MediCare.Patient[] beds = new MediCare.Patient[20];

        int[] patientCount = {0};

        MediCare.registerPatient(
                patients, patientCount, 1001, "John", "Smith", 25, "Male", "Flu", MediCare.PatientCategory.INPATIENT
        );

        MediCare.allocateBed(
                patients, patientCount[0], beds, 1001
        );

        boolean result = MediCare.releaseBed(
                beds,
                1001
        );

        assertTrue(result);
        assertNull(beds[0]);
    }
    
    @Test
    void testPreventDuplicatePatientId() {

        MediCare.Patient[] patients = new MediCare.Patient[20];
        int[] patientCount = {0};

        boolean firstResult = MediCare.registerPatient(
                patients, patientCount, 1001, "John", "Smith", 25, "Male", "Flu", MediCare.PatientCategory.OUTPATIENT
        );

        boolean secondResult = MediCare.registerPatient(
                patients, patientCount, 1001, "James", "Jones", 30, "Male", "Cold", MediCare.PatientCategory.OUTPATIENT
        );

        assertTrue(firstResult);
        assertFalse(secondResult);
        assertEquals(1, patientCount[0]);
        assertEquals("John", patients[0].firstName);
    }
    
    @Test
    void testPreventAllocatingOccupiedBed() {

        MediCare.Patient[] patients = new MediCare.Patient[20];
        MediCare.Patient[] beds = new MediCare.Patient[20];

        int[] patientCount = {0};


        MediCare.registerPatient(
                patients, patientCount, 1001, "John", "Smith", 25, "Male", "Flu", MediCare.PatientCategory.INPATIENT
        );

        MediCare.registerPatient(
                patients, patientCount, 1002, "James", "Jones", 30, "Male", "Cold", MediCare.PatientCategory.INPATIENT
        );

        boolean firstAllocation = MediCare.allocateBed(
                patients,
                patientCount[0],
                beds,
                1001
        );

        boolean secondAllocation = false;

        if (beds[0] != null) {
            secondAllocation = MediCare.allocateBed(
                    patients, patientCount[0], beds, 1002
            );
        }

        assertTrue(firstAllocation);
        assertTrue(secondAllocation);
        assertEquals(1001, beds[0].patientId);
        assertEquals(1002, beds[1].patientId);
    }
    
    @Test
    void testPreventAllocationWhenAllBedsOccupied() {

        MediCare.Patient[] patients = new MediCare.Patient[21];
        MediCare.Patient[] beds = new MediCare.Patient[20];

        int[] patientCount = {0};

        for (int i = 0; i < 21; i++) {

            MediCare.registerPatient(
                    patients, patientCount, 1001 + i, "Patient", "Test" + i, 25, "Male", "Flu", MediCare.PatientCategory.INPATIENT
            );
        }

        for (int i = 0; i < 20; i++) {

            boolean result = MediCare.allocateBed(
                    patients, patientCount[0], beds, 1001 + i
            );

            assertTrue(result);
        }
        boolean result = MediCare.allocateBed(
                patients, patientCount[0], beds, 1021
        );

        assertFalse(result);

        for (int i = 0; i < 20; i++) {
            assertNotNull(beds[i]);
        }
    }
    
    @Test
    void testSortPatientsBySurname() {

        MediCare.Patient[] patients = new MediCare.Patient[20];
        int[] patientCount = {0};

        MediCare.registerPatient(
                patients, patientCount, 1001, "John", "Smith", 25, "Male", "Flu", MediCare.PatientCategory.OUTPATIENT
        );

        MediCare.registerPatient(
                patients, patientCount, 1002, "James", "Adams", 30, "Male", "Cold", MediCare.PatientCategory.OUTPATIENT
        );

        MediCare.registerPatient(
                patients, patientCount, 1003, "Sarah", "Jones", 28, "Female", "Fever", MediCare.PatientCategory.OUTPATIENT
        );

        MediCare.sortBySurname(patients, patientCount[0]);

        assertEquals("Adams", patients[0].lastName);
        assertEquals("Jones", patients[1].lastName);
        assertEquals("Smith", patients[2].lastName);
    }
    
    @Test
    void testSortPatientsById() {

        MediCare.Patient[] patients = new MediCare.Patient[20];
        int[] patientCount = {0};

        MediCare.registerPatient(
                patients, patientCount, 1003, "Sarah", "Jones", 28, "Female", "Fever", MediCare.PatientCategory.OUTPATIENT
        );

        MediCare.registerPatient(
                patients, patientCount, 1001, "John", "Smith", 25, "Male", "Flu", MediCare.PatientCategory.OUTPATIENT
        );

        MediCare.registerPatient(
                patients, patientCount, 1002, "James", "Adams", 30, "Male", "Cold", MediCare.PatientCategory.OUTPATIENT
        );

        MediCare.sortById(patients, patientCount[0]);

        assertEquals(1001, patients[0].patientId);
        assertEquals(1002, patients[1].patientId);
        assertEquals(1003, patients[2].patientId);
    }
    
}