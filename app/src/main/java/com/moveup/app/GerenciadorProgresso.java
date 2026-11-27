
package com.moveup.app;

import android.content.Context;
import android.content.SharedPreferences;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;

public class GerenciadorProgresso {

    private final SharedPreferences preferencias;

    public GerenciadorProgresso(Context context) {

        preferencias = context.getSharedPreferences(
                "MoveUpProgresso",
                Context.MODE_PRIVATE
        );
    }

    public int getTotalTreinos() {
        return preferencias.getInt("totalTreinos", 0);
    }

    public int getRecorde() {
        return preferencias.getInt("recorde", 0);
    }

    public String getUltimoTreino() {
        return preferencias.getString("ultimoTreino", "");
    }

    public int getStreak() {

        String ultimoTreino = getUltimoTreino();

        if (ultimoTreino.equals(getDataHoje())
                || ultimoTreino.equals(getDataOntem())) {

            return preferencias.getInt("streak", 0);
        }

        return 0;
    }

    public void registrarTreino() {

        int totalTreinos = getTotalTreinos() + 1;
        int streak = getStreak();
        int recorde = getRecorde();

        String hoje = getDataHoje();
        String ontem = getDataOntem();
        String ultimoTreino = getUltimoTreino();

        if (ultimoTreino.equals(hoje)) {

            // Já treinou hoje: mantém o streak.

        } else if (ultimoTreino.equals(ontem)) {

            streak++;

        } else {

            streak = 1;
        }

        if (streak > recorde) {
            recorde = streak;
        }

        preferencias.edit()
                .putInt("totalTreinos", totalTreinos)
                .putInt("streak", streak)
                .putInt("recorde", recorde)
                .putString("ultimoTreino", hoje)
                .apply();
    }

    public String getRecompensa() {

        int recorde = getRecorde();

        if (recorde >= 30) {
            return "Lenda MoveUp";
        } else if (recorde >= 15) {
            return "Atleta dedicado";
        } else if (recorde >= 7) {
            return "Uma semana de evolução";
        } else if (recorde >= 3) {
            return "Primeiros passos";
        }

        return "Iniciante";
    }

    private String getDataHoje() {

        SimpleDateFormat formato =
                new SimpleDateFormat("yyyy-MM-dd", Locale.US);

        return formato.format(
                Calendar.getInstance().getTime()
        );
    }

    private String getDataOntem() {

        Calendar calendario = Calendar.getInstance();

        calendario.add(Calendar.DAY_OF_YEAR, -1);

        SimpleDateFormat formato =
                new SimpleDateFormat("yyyy-MM-dd", Locale.US);

        return formato.format(calendario.getTime());
    }
}
