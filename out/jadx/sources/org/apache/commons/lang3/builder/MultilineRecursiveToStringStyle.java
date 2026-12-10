package org.apache.commons.lang3.builder;

import com.json.C14170v8;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import org.apache.commons.lang3.ClassUtils;

/* JADX INFO: loaded from: classes12.dex */
public class MultilineRecursiveToStringStyle extends RecursiveToStringStyle {

    /* JADX INFO: renamed from: E */
    private int f185572E;

    /* JADX INFO: renamed from: E0 */
    private void m163189E0() {
        m163270m0("{" + System.lineSeparator() + ((Object) m163190F0(this.f185572E)));
        m163268l0(StringUtils.COMMA + System.lineSeparator() + ((Object) m163190F0(this.f185572E)));
        m163267k0(System.lineSeparator() + ((Object) m163190F0(this.f185572E + (-2))) + "}");
        m163273o0(C14170v8.i.f104246d + System.lineSeparator() + ((Object) m163190F0(this.f185572E)));
        m163278r0(StringUtils.COMMA + System.lineSeparator() + ((Object) m163190F0(this.f185572E)));
        m163272n0(System.lineSeparator() + ((Object) m163190F0(this.f185572E + (-2))) + C14170v8.i.f104248e);
    }

    /* JADX INFO: renamed from: F0 */
    private StringBuilder m163190F0(int i3) {
        StringBuilder sb = new StringBuilder();
        for (int i4 = 0; i4 < i3; i4++) {
            sb.append(" ");
        }
        return sb;
    }

    @Override // org.apache.commons.lang3.builder.ToStringStyle
    /* JADX INFO: renamed from: A */
    protected void mo163191A(StringBuffer stringBuffer, String str, short[] sArr) {
        this.f185572E += 2;
        m163189E0();
        super.mo163191A(stringBuffer, str, sArr);
        this.f185572E -= 2;
        m163189E0();
    }

    @Override // org.apache.commons.lang3.builder.ToStringStyle
    /* JADX INFO: renamed from: B */
    protected void mo163192B(StringBuffer stringBuffer, String str, boolean[] zArr) {
        this.f185572E += 2;
        m163189E0();
        super.mo163192B(stringBuffer, str, zArr);
        this.f185572E -= 2;
        m163189E0();
    }

    @Override // org.apache.commons.lang3.builder.ToStringStyle
    /* JADX INFO: renamed from: f0 */
    protected void mo163193f0(StringBuffer stringBuffer, String str, Object obj) {
        this.f185572E += 2;
        m163189E0();
        super.mo163193f0(stringBuffer, str, obj);
        this.f185572E -= 2;
        m163189E0();
    }

    @Override // org.apache.commons.lang3.builder.RecursiveToStringStyle, org.apache.commons.lang3.builder.ToStringStyle
    /* JADX INFO: renamed from: o */
    public void mo162995o(StringBuffer stringBuffer, String str, Object obj) {
        if (ClassUtils.m163067i(obj.getClass()) || String.class.equals(obj.getClass()) || !m163201D0(obj.getClass())) {
            super.mo162995o(stringBuffer, str, obj);
            return;
        }
        this.f185572E += 2;
        m163189E0();
        stringBuffer.append(ReflectionToStringBuilder.m163204s(obj, this));
        this.f185572E -= 2;
        m163189E0();
    }

    @Override // org.apache.commons.lang3.builder.ToStringStyle
    /* JADX INFO: renamed from: t */
    protected void mo163194t(StringBuffer stringBuffer, String str, byte[] bArr) {
        this.f185572E += 2;
        m163189E0();
        super.mo163194t(stringBuffer, str, bArr);
        this.f185572E -= 2;
        m163189E0();
    }

    @Override // org.apache.commons.lang3.builder.ToStringStyle
    /* JADX INFO: renamed from: u */
    protected void mo163195u(StringBuffer stringBuffer, String str, char[] cArr) {
        this.f185572E += 2;
        m163189E0();
        super.mo163195u(stringBuffer, str, cArr);
        this.f185572E -= 2;
        m163189E0();
    }

    @Override // org.apache.commons.lang3.builder.ToStringStyle
    /* JADX INFO: renamed from: v */
    protected void mo163196v(StringBuffer stringBuffer, String str, double[] dArr) {
        this.f185572E += 2;
        m163189E0();
        super.mo163196v(stringBuffer, str, dArr);
        this.f185572E -= 2;
        m163189E0();
    }

    @Override // org.apache.commons.lang3.builder.ToStringStyle
    /* JADX INFO: renamed from: w */
    protected void mo163197w(StringBuffer stringBuffer, String str, float[] fArr) {
        this.f185572E += 2;
        m163189E0();
        super.mo163197w(stringBuffer, str, fArr);
        this.f185572E -= 2;
        m163189E0();
    }

    @Override // org.apache.commons.lang3.builder.ToStringStyle
    /* JADX INFO: renamed from: x */
    protected void mo163198x(StringBuffer stringBuffer, String str, int[] iArr) {
        this.f185572E += 2;
        m163189E0();
        super.mo163198x(stringBuffer, str, iArr);
        this.f185572E -= 2;
        m163189E0();
    }

    @Override // org.apache.commons.lang3.builder.ToStringStyle
    /* JADX INFO: renamed from: y */
    protected void mo163199y(StringBuffer stringBuffer, String str, long[] jArr) {
        this.f185572E += 2;
        m163189E0();
        super.mo163199y(stringBuffer, str, jArr);
        this.f185572E -= 2;
        m163189E0();
    }

    @Override // org.apache.commons.lang3.builder.ToStringStyle
    /* JADX INFO: renamed from: z */
    protected void mo163200z(StringBuffer stringBuffer, String str, Object[] objArr) {
        this.f185572E += 2;
        m163189E0();
        super.mo163200z(stringBuffer, str, objArr);
        this.f185572E -= 2;
        m163189E0();
    }
}
