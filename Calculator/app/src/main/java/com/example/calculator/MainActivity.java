package com.example.calculator;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;

import org.mozilla.javascript.Context;
import org.mozilla.javascript.Scriptable;

public class MainActivity extends AppCompatActivity implements View.OnClickListener {

    TextView input1, input2;

    MaterialButton Btnac, Btnbs, Btnper, Btndiv, Btnmul, Btnmin, Btnadd, Btneql;
    MaterialButton Btndot, Btnzero, Btnone, Btntwo, Btnthree, Btnfour, Btnfive, Btnsix, Btnseven, Btneight, Btnnine;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        input1 = findViewById(R.id.txtviv1);
        input2 = findViewById(R.id.txtviv2);

        assignId(Btnac, R.id.btnAC);
        assignId(Btnbs, R.id.btnBS);
        assignId(Btnper, R.id.btnPER);
        assignId(Btndiv, R.id.btnDIV);
        assignId(Btnmul, R.id.btnMUL);
        assignId(Btnmin, R.id.btnMIN);  // Corrected button ID
        assignId(Btnadd, R.id.btnADD);
        assignId(Btneql, R.id.btnEQL);
        assignId(Btndot, R.id.btnDOT);
        assignId(Btnzero, R.id.btn0);
        assignId(Btnone, R.id.btn1);
        assignId(Btntwo, R.id.btn2);
        assignId(Btnthree, R.id.btn3);
        assignId(Btnfour, R.id.btn4);
        assignId(Btnfive, R.id.btn5);
        assignId(Btnsix, R.id.btn6);
        assignId(Btnseven, R.id.btn7);
        assignId(Btneight, R.id.btn8);
        assignId(Btnnine, R.id.btn9);
    }

    void assignId(MaterialButton btn, int id) {
        btn = findViewById(id);
        btn.setOnClickListener(this);
    }

    @Override
    public void onClick(View view) {
        MaterialButton button = (MaterialButton) view;
        String buttonText = button.getText().toString();
        String dataToCalculate = input1.getText().toString();

        if (buttonText.equals("AC")) {
            input1.setText("");
            input2.setText("0");
            return;
        }

        if (buttonText.equals("=")) {
            input1.setText(input2.getText());
            return;
        }

        if (buttonText.equals("C")) {
            if (!dataToCalculate.isEmpty()) {
                dataToCalculate = dataToCalculate.substring(0, dataToCalculate.length() - 1);
            }
        } else {
            dataToCalculate += buttonText;
        }

        input1.setText(dataToCalculate);

        String findResult = getResult(dataToCalculate);
        if (!findResult.equals("Err")) {
            input2.setText(findResult);
        }
    }

    private String getResult(String data) {
        try {
            Context context = Context.enter();
            context.setOptimizationLevel(-1);
            Scriptable scriptable = context.initStandardObjects();
            String finalResult = context.evaluateString(scriptable, data, "JavaScript", 1, null).toString();
//            Context.exit();

            if (finalResult.endsWith(".0")) {
                finalResult = finalResult.replace(".0", "");
            }

            return finalResult;
        } catch (Exception e) {
            return "Err";
        }
    }
}
