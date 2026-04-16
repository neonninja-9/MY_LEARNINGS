# Java Interview Prep Programs

This folder contains topic-wise Java programs for concept building from an interview-preparation point of view.

## Directory Order

- `01_Basics`
- `02_ControlFlow`
- `03_Arrays_Strings`
- `04_Methods_Recursion`
- `05_OOP`
- `06_Collections`
- `07_ExceptionHandling`
- `08_FileHandling`
- `09_Multithreading`
- `10_Java8`
- `11_CommonInterviewPrograms`

## Compile Everything

```bash
find InterviewPrep -name "*.java" -print0 | xargs -0 javac
```

## Run One Program

```bash
cd InterviewPrep/05_OOP
javac EncapsulationDemo.java
java EncapsulationDemo
```

Most files use fixed sample data so you can understand the concept quickly. A few beginner files such as `InputOutputDemo.java` accept console input.
