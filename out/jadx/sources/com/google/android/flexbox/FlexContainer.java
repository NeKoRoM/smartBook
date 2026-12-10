package com.google.android.flexbox;

import android.view.View;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
interface FlexContainer {
    /* JADX INFO: renamed from: A */
    void mo74372A(int i3, View view);

    /* JADX INFO: renamed from: D */
    boolean mo74373D();

    /* JADX INFO: renamed from: c */
    void mo74374c(View view, int i3, int i4, FlexLine flexLine);

    int getAlignContent();

    int getAlignItems();

    int getFlexDirection();

    int getFlexItemCount();

    List getFlexLinesInternal();

    int getFlexWrap();

    int getLargestMainSize();

    int getMaxLine();

    int getPaddingBottom();

    int getPaddingEnd();

    int getPaddingLeft();

    int getPaddingRight();

    int getPaddingStart();

    int getPaddingTop();

    int getSumOfCrossSize();

    /* JADX INFO: renamed from: h */
    View mo74375h(int i3);

    /* JADX INFO: renamed from: j */
    int mo74376j(int i3, int i4, int i5);

    /* JADX INFO: renamed from: k */
    int mo74377k(View view);

    /* JADX INFO: renamed from: m */
    View mo74378m(int i3);

    /* JADX INFO: renamed from: o */
    int mo74379o(View view, int i3, int i4);

    /* JADX INFO: renamed from: r */
    int mo74380r(int i3, int i4, int i5);

    void setFlexLines(List list);

    /* JADX INFO: renamed from: z */
    void mo74381z(FlexLine flexLine);
}
