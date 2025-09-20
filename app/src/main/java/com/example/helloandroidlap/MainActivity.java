package com.example.helloandroidlap;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity implements View.OnClickListener {

    private TextView textViewResultDisplay;
    private Button button0, button1, button2, button3, button4, button5, button6, button7, button8, button9;
    private Button buttonAdd, buttonMinus, buttonMultiple, buttonDivide, buttonResult, buttonDelete;

    private StringBuilder currentNumber = new StringBuilder();
    private String operand1 = null;
    private String operator = null;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        textViewResultDisplay = findViewById(R.id.textViewResultDisplay);

        button0 = findViewById(R.id.button0);
        button1 = findViewById(R.id.button1);
        button2 = findViewById(R.id.button2);
        button3 = findViewById(R.id.button3);
        button4 = findViewById(R.id.button4);
        button5 = findViewById(R.id.button5);
        button6 = findViewById(R.id.button6);
        button7 = findViewById(R.id.button7);
        button8 = findViewById(R.id.button8);
        button9 = findViewById(R.id.button9);

        buttonAdd = findViewById(R.id.buttonAdd);
        buttonMinus = findViewById(R.id.buttonMinus);
        buttonMultiple = findViewById(R.id.buttonMultiple);
        buttonDivide = findViewById(R.id.buttonDivide);
        buttonResult = findViewById(R.id.buttonResult);
        buttonDelete = findViewById(R.id.buttonDelete);

        button0.setOnClickListener(this);
        button1.setOnClickListener(this);
        button2.setOnClickListener(this);
        button3.setOnClickListener(this);
        button4.setOnClickListener(this);
        button5.setOnClickListener(this);
        button6.setOnClickListener(this);
        button7.setOnClickListener(this);
        button8.setOnClickListener(this);
        button9.setOnClickListener(this);

        buttonAdd.setOnClickListener(this);
        buttonMinus.setOnClickListener(this);
        buttonMultiple.setOnClickListener(this);
        buttonDivide.setOnClickListener(this);
        buttonResult.setOnClickListener(this);
        buttonDelete.setOnClickListener(this);

        updateDisplay("0");
    }

    private void updateDisplay(String text) {
        textViewResultDisplay.setText(text);
    }

    private void appendNumber(String number) {
        currentNumber.append(number);
        updateDisplay(currentNumber.toString());
    }

    private void chooseOperator(String op) {
        if (currentNumber.length() > 0) {
            operand1 = currentNumber.toString();
            currentNumber.setLength(0); // Clear current number
        } else if (operand1 == null && textViewResultDisplay.getText().toString().equals("0")) {
            // Edge case: operator pressed before any number, treat 0 as operand1
             operand1 = "0";
        } else if (operand1 == null) {
            // Handles case where an operator is pressed after a calculation
            operand1 = textViewResultDisplay.getText().toString();
        }
        // Allow changing operator if no new number has been entered
        operator = op;
        // Optionally, display the operator or operand1 + operator
        updateDisplay(operand1 + " " + operator);

    }

    private void calculateResult() {
        if (operand1 == null || operator == null || currentNumber.length() == 0) {
            // Not enough info to calculate
            if (operand1 != null && operator != null && currentNumber.length() == 0 && textViewResultDisplay.getText().toString().contains(operator)){
                 // Special case: User presses "5", "+", "=" -> should be "5+5=10" (some calculators do this)
                 // For now, we'll just ignore if currentNumber is empty or show error
                 // Or, if currentNumber is empty, assume operand2 is same as operand1
                 currentNumber.append(operand1); // Or handle error appropriately
            } else {
                 return;
            }
        }

        double num1 = Double.parseDouble(operand1);
        double num2 = Double.parseDouble(currentNumber.toString());
        double result = 0;

        switch (operator) {
            case "+":
                result = num1 + num2;
                break;
            case "-":
                result = num1 - num2;
                break;
            case "*":
                result = num1 * num2;
                break;
            case "/":
                if (num2 == 0) {
                    updateDisplay("Error");
                    clearCalculatorState();
                    return;
                }
                result = num1 / num2;
                break;
        }
        // Check if result is an integer
        if (result == (long) result) {
            updateDisplay(String.format("%d", (long) result));
        } else {
            updateDisplay(String.format("%s", result));
        }
        clearCalculatorStateForNewCalculation(String.valueOf(result == (long) result ? (long)result : result));
    }
    
    private void clearCalculatorStateForNewCalculation(String resultToKeep) {
        operand1 = resultToKeep; // Result becomes the new operand1 for chained calculations
        operator = null;
        currentNumber.setLength(0);
    }

    private void clearCalculatorState() {
        currentNumber.setLength(0);
        operand1 = null;
        operator = null;
        updateDisplay("0");
    }


    @Override
    public void onClick(View v) {
        int id = v.getId();
        if (id == R.id.button0) {
            if (currentNumber.length() > 0 || !textViewResultDisplay.getText().toString().equals("0")) { // Allow 0 if it's not the first digit unless display is already non-zero
                 appendNumber("0");
            } else if (currentNumber.length() == 0 && operand1 != null && operator != null){ // starting a new number after an operator
                 appendNumber("0");
            }
        } else if (id == R.id.button1) {
            appendNumber("1");
        } else if (id == R.id.button2) {
            appendNumber("2");
        } else if (id == R.id.button3) {
            appendNumber("3");
        } else if (id == R.id.button4) {
            appendNumber("4");
        } else if (id == R.id.button5) {
            appendNumber("5");
        } else if (id == R.id.button6) {
            appendNumber("6");
        } else if (id == R.id.button7) {
            appendNumber("7");
        } else if (id == R.id.button8) {
            appendNumber("8");
        } else if (id == R.id.button9) {
            appendNumber("9");
        } else if (id == R.id.buttonAdd) {
            chooseOperator("+");
        } else if (id == R.id.buttonMinus) {
            chooseOperator("-");
        } else if (id == R.id.buttonMultiple) {
            chooseOperator("*");
        } else if (id == R.id.buttonDivide) {
            chooseOperator("/");
        } else if (id == R.id.buttonResult) {
            calculateResult();
        } else if (id == R.id.buttonDelete) {
            clearCalculatorState();
        }
    }
}
