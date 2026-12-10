package com.yandex.mobile.ads.impl;

import android.text.SpannableStringBuilder;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import androidx.annotation.Nullable;
import java.util.ArrayDeque;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
final class l02 {
    @Nullable
    /* JADX INFO: renamed from: a */
    public static m02 m138352a(@Nullable m02 m02Var, @Nullable String[] strArr, Map<String, m02> map) {
        int i3 = 0;
        if (m02Var == null) {
            if (strArr == null) {
                return null;
            }
            if (strArr.length == 1) {
                return map.get(strArr[0]);
            }
            if (strArr.length > 1) {
                m02 m02Var2 = new m02();
                int length = strArr.length;
                while (i3 < length) {
                    m02Var2.m138708a(map.get(strArr[i3]));
                    i3++;
                }
                return m02Var2;
            }
        } else {
            if (strArr != null && strArr.length == 1) {
                return m02Var.m138708a(map.get(strArr[0]));
            }
            if (strArr != null && strArr.length > 1) {
                int length2 = strArr.length;
                while (i3 < length2) {
                    m02Var.m138708a(map.get(strArr[i3]));
                    i3++;
                }
            }
        }
        return m02Var;
    }

    /* JADX INFO: renamed from: a */
    public static void m138353a(SpannableStringBuilder spannableStringBuilder, int i3, int i4, m02 m02Var, @Nullable j02 j02Var, Map map, int i5) {
        j02 j02Var2;
        if (m02Var.m138734k() != -1) {
            spannableStringBuilder.setSpan(new StyleSpan(m02Var.m138734k()), i3, i4, 33);
        }
        if (m02Var.m138740q()) {
            spannableStringBuilder.setSpan(new StrikethroughSpan(), i3, i4, 33);
        }
        if (m02Var.m138741r()) {
            spannableStringBuilder.setSpan(new UnderlineSpan(), i3, i4, 33);
        }
        if (m02Var.m138739p()) {
            su1.m140878a(spannableStringBuilder, new ForegroundColorSpan(m02Var.m138714b()), i3, i4);
        }
        if (m02Var.m138738o()) {
            su1.m140878a(spannableStringBuilder, new BackgroundColorSpan(m02Var.m138706a()), i3, i4);
        }
        if (m02Var.m138721c() != null) {
            su1.m140878a(spannableStringBuilder, new TypefaceSpan(m02Var.m138721c()), i3, i4);
        }
        if (m02Var.m138737n() != null) {
            m02Var.m138737n().getClass();
            su1.m140878a(spannableStringBuilder, new px1(), i3, i4);
        }
        int iM138732i = m02Var.m138732i();
        if (iM138732i == 2) {
            while (true) {
                j02Var2 = null;
                if (j02Var == null) {
                    j02Var = null;
                    break;
                }
                m02 m02VarM138352a = m138352a(j02Var.f153994f, j02Var.m137646c(), map);
                if (m02VarM138352a != null && m02VarM138352a.m138732i() == 1) {
                    break;
                } else {
                    j02Var = j02Var.f153998j;
                }
            }
            if (j02Var != null) {
                ArrayDeque arrayDeque = new ArrayDeque();
                arrayDeque.push(j02Var);
                while (!arrayDeque.isEmpty()) {
                    j02 j02Var3 = (j02) arrayDeque.pop();
                    m02 m02VarM138352a2 = m138352a(j02Var3.f153994f, j02Var3.m137646c(), map);
                    if (m02VarM138352a2 != null && m02VarM138352a2.m138732i() == 3) {
                        j02Var2 = j02Var3;
                        break;
                    }
                    for (int iM137640a = j02Var3.m137640a() - 1; iM137640a >= 0; iM137640a--) {
                        arrayDeque.push(j02Var3.m137641a(iM137640a));
                    }
                }
                if (j02Var2 != null) {
                    if (j02Var2.m137640a() != 1 || j02Var2.m137641a(0).f153990b == null) {
                        oo0.m139505c("TtmlRenderUtil", "Skipping rubyText node without exactly one text child.");
                    } else {
                        String str = j02Var2.m137641a(0).f153990b;
                        int i6 = u12.f159069a;
                        m02 m02VarM138352a3 = m138352a(j02Var2.f153994f, j02Var2.m137646c(), map);
                        if (m02VarM138352a3 == null || m02VarM138352a3.m138731h() == -1) {
                            m138352a(j02Var.f153994f, j02Var.m137646c(), map);
                        }
                        spannableStringBuilder.setSpan(new km1(), i3, i4, 33);
                    }
                }
            }
        } else if (iM138732i == 3 || iM138732i == 4) {
            spannableStringBuilder.setSpan(new C21705gy(), i3, i4, 33);
        }
        if (m02Var.m138736m()) {
            su1.m140878a(spannableStringBuilder, new vb0(), i3, i4);
        }
        int iM138726e = m02Var.m138726e();
        if (iM138726e == 1) {
            su1.m140878a(spannableStringBuilder, new AbsoluteSizeSpan((int) m02Var.m138723d(), true), i3, i4);
        } else if (iM138726e == 2) {
            su1.m140878a(spannableStringBuilder, new RelativeSizeSpan(m02Var.m138723d()), i3, i4);
        } else {
            if (iM138726e != 3) {
                return;
            }
            su1.m140878a(spannableStringBuilder, new RelativeSizeSpan(m02Var.m138723d() / 100.0f), i3, i4);
        }
    }
}
