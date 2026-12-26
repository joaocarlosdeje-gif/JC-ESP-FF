package com.jc.espff;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends Activity {
    private final int bg = Color.rgb(7, 13, 24);
    private final int panel = Color.rgb(15, 26, 44);
    private final int blue = Color.rgb(32, 184, 255);
    private LinearLayout root;
    private TextView demoStatus;

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        getWindow().setStatusBarColor(bg);
        getWindow().setNavigationBarColor(bg);
        ScrollView scroll = new ScrollView(this);
        scroll.setFillViewport(true);
        root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(dp(20), dp(24), dp(20), dp(24));
        root.setBackgroundColor(bg);
        scroll.addView(root);
        setContentView(scroll);

        TextView brand = text("JC ESP FF", 29, Color.WHITE, true);
        root.addView(brand);
        TextView sub = text("PAINEL DE DEMONSTRAÇÃO  •  ANDROID", 11, blue, true);
        LinearLayout.LayoutParams sp = params(-2, -2); sp.topMargin = dp(5); root.addView(sub, sp);
        TextView note = text("Modo visual: os indicadores abaixo são fictícios e servem apenas para testar o painel. O app não lê nem altera o Free Fire.", 13, Color.LTGRAY, false);
        LinearLayout.LayoutParams np = params(-1, -2); np.topMargin = dp(18); np.bottomMargin = dp(18); root.addView(note, np);

        section("CONTROLES ESP");
        addToggle("ESP BOX", "Exibe caixas de exemplo na prévia.", true);
        addToggle("ESP LINHA", "Exibe linhas ilustrativas na prévia.", true);
        addToggle("ESP NOME", "Exibe nomes fictícios na prévia.", true);
        addToggle("ESP DISTÂNCIA", "Exibe distâncias simuladas.", true);
        addToggle("MENU FLUTUANTE", "Alterna o botão demonstrativo dentro deste app.", false);

        section("PRÉVIA DE INDICADORES");

package com.jc.espff;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends Activity {

    private final int bg = Color.rgb(7, 13, 24);
    private final int panel = Color.rgb(15, 26, 44);
    private final int blue = Color.rgb(32, 184, 255);

    private LinearLayout root;
    private LinearLayout previewList;
    private TextView demoStatus;
    private Button floatingButton;

    private boolean box = true;
    private boolean line = true;
    private boolean name = true;
    private boolean distance = true;

    private boolean floating = false;

    @Override
    public void onCreate(Bundle state) {
        super.onCreate(state);

        getWindow().setStatusBarColor(bg);
        getWindow().setNavigationBarColor(bg);

        ScrollView scroll = new ScrollView(this);

        root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(dp(20), dp(24), dp(20), dp(24));
        root.setBackgroundColor(bg);

        scroll.addView(root);
        setContentView(scroll);

        TextView brand = text("JC ESP FF", 29, Color.WHITE, true);
        root.addView(brand);

        TextView sub = text(
                "PAINEL DE DEMONSTRAÇÃO • ANDROID",
                11, blue, true
        );

        LinearLayout.LayoutParams sp = params(-2, -2);
        sp.topMargin = dp(5);
        root.addView(sub, sp);

        TextView note = text(
                "Demonstração visual com indicadores fictícios. " +
                "Não lê nem altera o Free Fire.",
                13, Color.LTGRAY, false
        );

        LinearLayout.LayoutParams np = params(-1, -2);
        np.topMargin = dp(18);
        np.bottomMargin = dp(18);
        root.addView(note, np);

        section("CONTROLES");

        addToggle("ESP BOX", "Mostrar caixas de demonstração.", true, 0);
        addToggle("ESP LINHA", "Mostrar linhas ilustrativas.", true, 1);
        addToggle("ESP NOME", "Mostrar nomes fictícios.", true, 2);
        addToggle("ESP DISTÂNCIA", "Mostrar distâncias simuladas.", true, 3);
        addToggle("MENU FLUTUANTE", "Mostrar botão demonstrativo.", false, 4);

        section("PRÉVIA DOS INDICADORES");

        demoStatus = text("DEMONSTRAÇÃO ATIVA", 12, blue, true);
        root.addView(demoStatus);

        previewList = new LinearLayout(this);
        previewList.setOrientation(LinearLayout.VERTICAL);

        LinearLayout.LayoutParams lp = params(-1, -2);
        lp.topMargin = dp(12);
        root.addView(previewList, lp);

        addPreview("JOGADOR EXEMPLO 01", "24 m");
        addPreview("JOGADOR EXEMPLO 02", "51 m");
        addPreview("JOGADOR EXEMPLO 03", "38 m");

        floatingButton = new Button(this);
        floatingButton.setText("JC • MENU");
        floatingButton.setTextColor(Color.WHITE);
        floatingButton.setBackground(round(blue, 30));

        LinearLayout.LayoutParams bp = params(-2, -2);
        bp.gravity = Gravity.END;
        bp.topMargin = dp(15);
        root.addView(floatingButton, bp);

        floatingButton.setVisibility(View.GONE);

        floatingButton.setOnClickListener(v ->
                Toast.makeText(
                        this,
                        "Menu demonstrativo JC ESP FF",
                        Toast.LENGTH_SHORT
                ).show()
        );

        TextView footer = text(
                "JC ESP FF | VERSÃO 1.1",
                10, Color.GRAY, true
        );

        footer.setGravity(Gravity.CENTER);

        LinearLayout.LayoutParams fp = params(-1, -2);
        fp.topMargin = dp(28);
        root.addView(footer, fp);

        refreshPreview();
    }

    private void section(String label) {
        TextView t = text(label, 12, blue, true);

        LinearLayout.LayoutParams p = params(-1, -2);
        p.topMargin = dp(20);
        p.bottomMargin = dp(10);

        root.addView(t, p);
    }

    private void addToggle(
            String title,
            String desc,
            boolean checked,
            int type
    ) {
        LinearLayout card = new LinearLayout(this);

        card.setGravity(Gravity.CENTER_VERTICAL);
        card.setPadding(dp(14), dp(12), dp(12), dp(12));
        card.setOrientation(LinearLayout.HORIZONTAL);
        card.setBackground(round(panel, 14));

        LinearLayout left = new LinearLayout(this);
        left.setOrientation(LinearLayout.VERTICAL);

        left.addView(text(title, 14, Color.WHITE, true));

        TextView detail = text(desc, 11, Color.LTGRAY, false);

        LinearLayout.LayoutParams d = params(-1, -2);
        d.topMargin = dp(4);
        left.addView(detail, d);

        card.addView(left, new LinearLayout.LayoutParams(0, -2, 1));

        Switch sw = new Switch(this);
        sw.setChecked(checked);

        sw.setOnCheckedChangeListener((button, value) -> {
            switch (type) {
                case 0:
                    box = value;
                    break;
                case 1:
                    line = value;
                    break;
                case 2:
                    name = value;
                    break;
                case 3:
                    distance = value;
                    break;
                case 4:
                    floating = value;
                    floatingButton.setVisibility(
                            value ? View.VISIBLE : View.GONE
                    );
                    break;
            }

            refreshPreview();
        });

        card.addView(sw);

        LinearLayout.LayoutParams cp = params(-1, -2);
        cp.bottomMargin = dp(9);

        root.addView(card, cp);
    }

    private void addPreview(String playerName, String meters) {

        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setPadding(dp(14), dp(13), dp(14), dp(13));

        card.setBackground(round(
                Color.rgb(10, 35, 54), 12
        ));

        TextView player = text(
                playerName, 14, Color.WHITE, true
        );

        card.addView(player);

        View lineView = new View(this);
        lineView.setBackgroundColor(blue);

        LinearLayout.LayoutParams lineParams = params(-1, dp(3));
        lineParams.topMargin = dp(10);
        lineParams.bottomMargin = dp(10);

        card.addView(lineView, lineParams);

        TextView dist = text(
                "DISTÂNCIA SIMULADA: " + meters,
                12, blue, true
        );

        LinearLayout.LayoutParams distParams = params(-2, -2);
        distParams.topMargin = dp(5);

        card.addView(dist, distParams);

        card.setTag(new View[]{
                player,
                lineView,
                dist
        });

        LinearLayout.LayoutParams cp = params(-1, -2);
        cp.bottomMargin = dp(10);

        previewList.addView(card, cp);
    }

    private void refreshPreview() {

        if (previewList == null) return;

        for (int i = 0; i < previewList.getChildCount(); i++) {

            LinearLayout card =
                    (LinearLayout) previewList.getChildAt(i);

            View[] views = (View[]) card.getTag();

            views[0].setVisibility(
                    name ? View.VISIBLE : View.GONE
            );

            views[1].setVisibility(
                    line ? View.VISIBLE : View.GONE
            );

            views[2].setVisibility(
                    distance ? View.VISIBLE : View.GONE
            );

            card.setBackground(
                    box
                            ? round(Color.rgb(10, 35, 54), 12)
                            : round(panel, 12)
            );
        }

        demoStatus.setText(
                "DEMONSTRAÇÃO ATIVA • CONTROLES ATUALIZADOS"
        );
    }

    private TextView text(
            String value,
            int size,
            int color,
            boolean bold
    ) {
        TextView t = new TextView(this);

        t.setText(value);
        t.setTextSize(size);
        t.setTextColor(color);

        if (bold) {
            t.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        }

        return t;
    }

    private GradientDrawable round(int color, int radius) {

        GradientDrawable d = new GradientDrawable();

        d.setColor(color);
        d.setCornerRadius(dp(radius));
        d.setStroke(dp(1), Color.rgb(25, 68, 98));

        return d;
    }

    private LinearLayout.LayoutParams params(int w, int h) {
        return new LinearLayout.LayoutParams(w, h);
    }

    private int dp(int v) {
        return (int) (
                v * getResources().getDisplayMetrics().density + 0.5f
        );
    }
}

