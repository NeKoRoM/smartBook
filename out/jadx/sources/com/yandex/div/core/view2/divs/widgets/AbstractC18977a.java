package com.yandex.div.core.view2.divs.widgets;

/* JADX INFO: renamed from: com.yandex.div.core.view2.divs.widgets.a */
/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class AbstractC18977a {
    /* JADX INFO: renamed from: a */
    public static void m122366a(DivBorderSupports divBorderSupports, int i3, int i4) {
        DivBorderDrawer divBorderDrawer = divBorderSupports.getDivBorderDrawer();
        if (divBorderDrawer != null) {
            divBorderDrawer.m122270t(i3, i4);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m122367b(DivBorderSupports divBorderSupports) {
        DivBorderDrawer divBorderDrawer = divBorderSupports.getDivBorderDrawer();
        if (divBorderDrawer != null) {
            divBorderDrawer.release();
        }
    }
}
