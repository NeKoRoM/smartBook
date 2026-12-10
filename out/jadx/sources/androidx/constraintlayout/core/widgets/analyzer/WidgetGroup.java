package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.LinearSystem;
import androidx.constraintlayout.core.widgets.Chain;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.core.widgets.ConstraintWidgetContainer;
import com.json.C14170v8;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public class WidgetGroup {

    /* JADX INFO: renamed from: g */
    static int f33273g;

    /* JADX INFO: renamed from: b */
    int f33275b;

    /* JADX INFO: renamed from: d */
    int f33277d;

    /* JADX INFO: renamed from: a */
    ArrayList f33274a = new ArrayList();

    /* JADX INFO: renamed from: c */
    boolean f33276c = false;

    /* JADX INFO: renamed from: e */
    ArrayList f33278e = null;

    /* JADX INFO: renamed from: f */
    private int f33279f = -1;

    /* JADX INFO: loaded from: classes7.dex */
    static class MeasureResult {

        /* JADX INFO: renamed from: a */
        WeakReference f33280a;

        /* JADX INFO: renamed from: b */
        int f33281b;

        /* JADX INFO: renamed from: c */
        int f33282c;

        /* JADX INFO: renamed from: d */
        int f33283d;

        /* JADX INFO: renamed from: e */
        int f33284e;

        /* JADX INFO: renamed from: f */
        int f33285f;

        /* JADX INFO: renamed from: g */
        int f33286g;

        MeasureResult(ConstraintWidget constraintWidget, LinearSystem linearSystem, int i3) {
            this.f33280a = new WeakReference(constraintWidget);
            this.f33281b = linearSystem.m24414A(constraintWidget.f33036Q);
            this.f33282c = linearSystem.m24414A(constraintWidget.f33038R);
            this.f33283d = linearSystem.m24414A(constraintWidget.f33040S);
            this.f33284e = linearSystem.m24414A(constraintWidget.f33042T);
            this.f33285f = linearSystem.m24414A(constraintWidget.f33044U);
            this.f33286g = i3;
        }
    }

    public WidgetGroup(int i3) {
        int i4 = f33273g;
        f33273g = i4 + 1;
        this.f33275b = i4;
        this.f33277d = i3;
    }

    /* JADX INFO: renamed from: e */
    private String m25520e() {
        int i3 = this.f33277d;
        if (i3 == 0) {
            return "Horizontal";
        }
        if (i3 == 1) {
            return "Vertical";
        }
        return i3 == 2 ? "Both" : "Unknown";
    }

    /* JADX INFO: renamed from: j */
    private int m25521j(LinearSystem linearSystem, ArrayList arrayList, int i3) {
        int iM24414A;
        int iM24414A2;
        ConstraintWidgetContainer constraintWidgetContainer = (ConstraintWidgetContainer) ((ConstraintWidget) arrayList.get(0)).m25243N();
        linearSystem.m24417G();
        constraintWidgetContainer.mo25165g(linearSystem, false);
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            ((ConstraintWidget) arrayList.get(i4)).mo25165g(linearSystem, false);
        }
        if (i3 == 0 && constraintWidgetContainer.f33120h1 > 0) {
            Chain.m25186b(constraintWidgetContainer, linearSystem, arrayList, 0);
        }
        if (i3 == 1 && constraintWidgetContainer.f33121i1 > 0) {
            Chain.m25186b(constraintWidgetContainer, linearSystem, arrayList, 1);
        }
        try {
            linearSystem.m24415C();
        } catch (Exception e3) {
            System.err.println(e3.toString() + "\n" + Arrays.toString(e3.getStackTrace()).replace(C14170v8.i.f104246d, "   at ").replace(StringUtils.COMMA, "\n   at").replace(C14170v8.i.f104248e, ""));
        }
        this.f33278e = new ArrayList();
        for (int i5 = 0; i5 < arrayList.size(); i5++) {
            this.f33278e.add(new MeasureResult((ConstraintWidget) arrayList.get(i5), linearSystem, i3));
        }
        if (i3 == 0) {
            iM24414A = linearSystem.m24414A(constraintWidgetContainer.f33036Q);
            iM24414A2 = linearSystem.m24414A(constraintWidgetContainer.f33040S);
            linearSystem.m24417G();
        } else {
            iM24414A = linearSystem.m24414A(constraintWidgetContainer.f33038R);
            iM24414A2 = linearSystem.m24414A(constraintWidgetContainer.f33042T);
            linearSystem.m24417G();
        }
        return iM24414A2 - iM24414A;
    }

    /* JADX INFO: renamed from: a */
    public boolean m25522a(ConstraintWidget constraintWidget) {
        if (this.f33274a.contains(constraintWidget)) {
            return false;
        }
        this.f33274a.add(constraintWidget);
        return true;
    }

    /* JADX INFO: renamed from: b */
    public void m25523b(ArrayList arrayList) {
        int size = this.f33274a.size();
        if (this.f33279f != -1 && size > 0) {
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                WidgetGroup widgetGroup = (WidgetGroup) arrayList.get(i3);
                if (this.f33279f == widgetGroup.f33275b) {
                    m25527g(this.f33277d, widgetGroup);
                }
            }
        }
        if (size == 0) {
            arrayList.remove(this);
        }
    }

    /* JADX INFO: renamed from: c */
    public int m25524c() {
        return this.f33275b;
    }

    /* JADX INFO: renamed from: d */
    public int m25525d() {
        return this.f33277d;
    }

    /* JADX INFO: renamed from: f */
    public int m25526f(LinearSystem linearSystem, int i3) {
        if (this.f33274a.size() == 0) {
            return 0;
        }
        return m25521j(linearSystem, this.f33274a, i3);
    }

    /* JADX INFO: renamed from: g */
    public void m25527g(int i3, WidgetGroup widgetGroup) {
        for (ConstraintWidget constraintWidget : this.f33274a) {
            widgetGroup.m25522a(constraintWidget);
            if (i3 == 0) {
                constraintWidget.f33041S0 = widgetGroup.m25524c();
            } else {
                constraintWidget.f33043T0 = widgetGroup.m25524c();
            }
        }
        this.f33279f = widgetGroup.f33275b;
    }

    /* JADX INFO: renamed from: h */
    public void m25528h(boolean z2) {
        this.f33276c = z2;
    }

    /* JADX INFO: renamed from: i */
    public void m25529i(int i3) {
        this.f33277d = i3;
    }

    public String toString() {
        String str = m25520e() + " [" + this.f33275b + "] <";
        Iterator it = this.f33274a.iterator();
        while (it.hasNext()) {
            str = str + " " + ((ConstraintWidget) it.next()).m25319v();
        }
        return str + " >";
    }
}
