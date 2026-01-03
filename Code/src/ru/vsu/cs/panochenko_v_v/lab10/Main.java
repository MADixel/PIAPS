package ru.vsu.cs.panochenko_v_v.lab10;

import java.util.ArrayList;
import java.util.Date;

public class Main {
    public static void main(String[] args) {
        // Проверяем работоспособность нашей системы
        // Определим экземпляры некоторых классов
        University univ = new University(new ArrayList<>(), "ЗаМКАДский университет");
        Faculty MathFac = new Faculty(univ, new ArrayList<>(), "Математический факультет");
        univ.addFaculty(MathFac);
        Institute institute = new Institute(MathFac, "Исследование простых чисел", "ЗаМКАДская площадь 1", new ArrayList<>());

        // AdministrativeStaff
        AdministrativeStaff administrativeStaff_1 = new AdministrativeStaff(MathFac, 24335, "Лариса Ивановна", "larochka@mail.com");
        administrativeStaff_1.manageWork();

        // ResearchStaff
        ResearchStaff researchStaff_1 = new ResearchStaff(MathFac, 24556, "Генадий Андреевич", "Gena@main.com", "Math");
        System.out.println(researchStaff_1.publishResearch() + "\n");

        // Lecturer
        Lecturer lecturer_1 = new Lecturer(MathFac, 22576, "Александр Андреевич", "sanya@main.com", "Math", new ArrayList<>());
        lecturer_1.teachCourse();
        System.out.println();

        // Course
        Course matStatCourse = new Course(1, "Матесатическая статистика", 80);
        Course matAnCourse = new Course(2, "Математический анализ", 100);
        lecturer_1.addCourse(matAnCourse);
        lecturer_1.addCourse(matStatCourse);
        System.out.println("Созданы курсы МатАнализа и МатСтатистики и приереплены к лектору\n");

        // Назначим декана
        MathFac.setDean(lecturer_1);
        System.out.println(MathFac.getDean().getName() + " назначен деканом факультета");

        // Institute
        institute.addResearchStaff(researchStaff_1);
        institute.addResearchStaff(lecturer_1);

        // Project
        Date startDate = new Date(System.currentTimeMillis());
        Date endDate = new Date(System.currentTimeMillis() + 200L * 1000 * 60 * 60 * 24);
        Project simpleNumbersProject = new Project("Изучение простых чисел", startDate, endDate);
        Project popularScienceProject = new Project("Научно-популярный сайт", startDate, endDate);
        System.out.println("Созданы проекты: \n- " + simpleNumbersProject.getName() + "\n- " + popularScienceProject.getName());
        System.out.println("Длительность " + simpleNumbersProject.calcDuration() + " дней \n");

        // Assigments
        ProjectAssignment assignment_1 = new ProjectAssignment(30, researchStaff_1, simpleNumbersProject);
        ProjectAssignment assignment_2 = new ProjectAssignment(20, lecturer_1, popularScienceProject);

        researchStaff_1.addAssigment(assignment_1);
        researchStaff_1.addProject(simpleNumbersProject);

        lecturer_1.addAssigment(assignment_2);
        lecturer_1.addProject(popularScienceProject);

        System.out.println("Созданы назначения (assignments): ");
        System.out.println("- " + assignment_1.getResearchStaff().getName() + " назначен на проект "
            + assignment_1.getProject().getName() + " на " + assignment_1.getHours() + " часов");
        System.out.println("- " + assignment_2.getResearchStaff().getName() + " назначен на проект "
                + assignment_2.getProject().getName() + " на " + assignment_2.getHours() + " часов");


        // Проверим счётчик сотрудников

        System.out.println("\n Созданно сотрудников: " + Employee.getCounter());
    }
}