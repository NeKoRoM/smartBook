package lecho.lib.hellocharts.formatter;

import android.util.Log;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import lecho.lib.hellocharts.util.FloatUtils;

/* JADX INFO: loaded from: classes3.dex */
public class ValueFormatterHelper {

    /* JADX INFO: renamed from: a */
    private int f183130a = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: b */
    private char[] f183131b = new char[0];

    /* JADX INFO: renamed from: c */
    private char[] f183132c = new char[0];

    /* JADX INFO: renamed from: d */
    private char f183133d = '.';

    /* JADX INFO: renamed from: a */
    public void m160833a(char[] cArr) {
        char[] cArr2 = this.f183131b;
        if (cArr2.length > 0) {
            System.arraycopy(cArr2, 0, cArr, cArr.length - cArr2.length, cArr2.length);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m160834b() {
        NumberFormat numberFormat = NumberFormat.getInstance();
        if (numberFormat instanceof DecimalFormat) {
            this.f183133d = ((DecimalFormat) numberFormat).getDecimalFormatSymbols().getDecimalSeparator();
        }
    }

    /* JADX INFO: renamed from: c */
    public int m160835c(char[] cArr, float f3, int i3) {
        return FloatUtils.m161145b(cArr, f3, cArr.length - this.f183131b.length, i3, this.f183133d);
    }

    /* JADX INFO: renamed from: d */
    public int m160836d(char[] cArr, float f3, int i3) {
        return m160837e(cArr, f3, i3, null);
    }

    /* JADX INFO: renamed from: e */
    public int m160837e(char[] cArr, float f3, int i3, char[] cArr2) {
        if (cArr2 == null) {
            int iM160835c = m160835c(cArr, f3, m160840h(i3));
            m160833a(cArr);
            m160842j(cArr, iM160835c);
            return iM160835c + m160841i().length + m160839g().length;
        }
        int length = cArr2.length;
        if (length > cArr.length) {
            Log.w("ValueFormatterHelper", "Label length is larger than buffer size(64chars), some chars will be skipped!");
            length = cArr.length;
        }
        System.arraycopy(cArr2, 0, cArr, cArr.length - length, length);
        return length;
    }

    /* JADX INFO: renamed from: f */
    public int m160838f(char[] cArr, float f3, char[] cArr2) {
        return m160837e(cArr, f3, 0, cArr2);
    }

    /* JADX INFO: renamed from: g */
    public char[] m160839g() {
        return this.f183131b;
    }

    /* JADX INFO: renamed from: h */
    public int m160840h(int i3) {
        int i4 = this.f183130a;
        return i4 < 0 ? i3 : i4;
    }

    /* JADX INFO: renamed from: i */
    public char[] m160841i() {
        return this.f183132c;
    }

    /* JADX INFO: renamed from: j */
    public void m160842j(char[] cArr, int i3) {
        char[] cArr2 = this.f183132c;
        if (cArr2.length > 0) {
            System.arraycopy(cArr2, 0, cArr, ((cArr.length - i3) - this.f183131b.length) - cArr2.length, cArr2.length);
        }
    }
}
