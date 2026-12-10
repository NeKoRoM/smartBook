package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.io.Serializable;
import java.util.Comparator;

/* JADX INFO: loaded from: classes14.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
final class GeneralRange<T> implements Serializable {

    /* JADX INFO: renamed from: b */
    private final Comparator f86629b;

    /* JADX INFO: renamed from: c */
    private final boolean f86630c;

    /* JADX INFO: renamed from: d */
    private final Object f86631d;

    /* JADX INFO: renamed from: f */
    private final BoundType f86632f;

    /* JADX INFO: renamed from: g */
    private final boolean f86633g;

    /* JADX INFO: renamed from: h */
    private final Object f86634h;

    /* JADX INFO: renamed from: i */
    private final BoundType f86635i;

    /* JADX WARN: Multi-variable type inference failed */
    private GeneralRange(Comparator comparator, boolean z2, Object obj, BoundType boundType, boolean z3, Object obj2, BoundType boundType2) {
        this.f86629b = (Comparator) Preconditions.m79303q(comparator);
        this.f86630c = z2;
        this.f86633g = z3;
        this.f86631d = obj;
        this.f86632f = (BoundType) Preconditions.m79303q(boundType);
        this.f86634h = obj2;
        this.f86635i = (BoundType) Preconditions.m79303q(boundType2);
        if (z2) {
            comparator.compare(NullnessCasts.m80854a(obj), NullnessCasts.m80854a(obj));
        }
        if (z3) {
            comparator.compare(NullnessCasts.m80854a(obj2), NullnessCasts.m80854a(obj2));
        }
        if (z2 && z3) {
            int iCompare = comparator.compare(NullnessCasts.m80854a(obj), NullnessCasts.m80854a(obj2));
            Preconditions.m79298l(iCompare <= 0, "lowerEndpoint (%s) > upperEndpoint (%s)", obj, obj2);
            if (iCompare == 0) {
                BoundType boundType3 = BoundType.OPEN;
                Preconditions.m79290d((boundType == boundType3 && boundType2 == boundType3) ? false : true);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    static GeneralRange m80098c(Comparator comparator, Object obj, BoundType boundType) {
        return new GeneralRange(comparator, true, obj, boundType, false, null, BoundType.OPEN);
    }

    /* JADX INFO: renamed from: o */
    static GeneralRange m80099o(Comparator comparator, Object obj, BoundType boundType) {
        return new GeneralRange(comparator, false, null, BoundType.OPEN, true, obj, boundType);
    }

    /* JADX INFO: renamed from: a */
    Comparator m80100a() {
        return this.f86629b;
    }

    /* JADX INFO: renamed from: b */
    boolean m80101b(Object obj) {
        return (m80110n(obj) || m80109m(obj)) ? false : true;
    }

    /* JADX INFO: renamed from: d */
    BoundType m80102d() {
        return this.f86632f;
    }

    /* JADX INFO: renamed from: e */
    Object m80103e() {
        return this.f86631d;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof GeneralRange)) {
            return false;
        }
        GeneralRange generalRange = (GeneralRange) obj;
        return this.f86629b.equals(generalRange.f86629b) && this.f86630c == generalRange.f86630c && this.f86633g == generalRange.f86633g && m80102d().equals(generalRange.m80102d()) && m80104f().equals(generalRange.m80104f()) && Objects.m79272a(m80103e(), generalRange.m80103e()) && Objects.m79272a(m80105g(), generalRange.m80105g());
    }

    /* JADX INFO: renamed from: f */
    BoundType m80104f() {
        return this.f86635i;
    }

    /* JADX INFO: renamed from: g */
    Object m80105g() {
        return this.f86634h;
    }

    public int hashCode() {
        return Objects.m79273b(this.f86629b, m80103e(), m80102d(), m80105g(), m80104f());
    }

    /* JADX INFO: renamed from: i */
    boolean m80106i() {
        return this.f86630c;
    }

    /* JADX INFO: renamed from: j */
    boolean m80107j() {
        return this.f86633g;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: k */
    GeneralRange m80108k(GeneralRange generalRange) {
        int iCompare;
        int iCompare2;
        Object obj;
        BoundType boundType;
        BoundType boundType2;
        int iCompare3;
        BoundType boundType3;
        Preconditions.m79303q(generalRange);
        Preconditions.m79290d(this.f86629b.equals(generalRange.f86629b));
        boolean z2 = this.f86630c;
        Object objM80103e = m80103e();
        BoundType boundTypeM80102d = m80102d();
        if (!m80106i()) {
            z2 = generalRange.f86630c;
            objM80103e = generalRange.m80103e();
            boundTypeM80102d = generalRange.m80102d();
        } else if (generalRange.m80106i() && ((iCompare = this.f86629b.compare(m80103e(), generalRange.m80103e())) < 0 || (iCompare == 0 && generalRange.m80102d() == BoundType.OPEN))) {
            objM80103e = generalRange.m80103e();
            boundTypeM80102d = generalRange.m80102d();
        }
        boolean z3 = z2;
        boolean z4 = this.f86633g;
        Object objM80105g = m80105g();
        BoundType boundTypeM80104f = m80104f();
        if (!m80107j()) {
            z4 = generalRange.f86633g;
            objM80105g = generalRange.m80105g();
            boundTypeM80104f = generalRange.m80104f();
        } else if (generalRange.m80107j() && ((iCompare2 = this.f86629b.compare(m80105g(), generalRange.m80105g())) > 0 || (iCompare2 == 0 && generalRange.m80104f() == BoundType.OPEN))) {
            objM80105g = generalRange.m80105g();
            boundTypeM80104f = generalRange.m80104f();
        }
        boolean z5 = z4;
        Object obj2 = objM80105g;
        if (z3 && z5 && ((iCompare3 = this.f86629b.compare(objM80103e, obj2)) > 0 || (iCompare3 == 0 && boundTypeM80102d == (boundType3 = BoundType.OPEN) && boundTypeM80104f == boundType3))) {
            boundType = BoundType.OPEN;
            boundType2 = BoundType.CLOSED;
            obj = obj2;
        } else {
            obj = objM80103e;
            boundType = boundTypeM80102d;
            boundType2 = boundTypeM80104f;
        }
        return new GeneralRange(this.f86629b, z3, obj, boundType, z5, obj2, boundType2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: m */
    boolean m80109m(Object obj) {
        if (!m80107j()) {
            return false;
        }
        int iCompare = this.f86629b.compare(obj, NullnessCasts.m80854a(m80105g()));
        return ((iCompare == 0) & (m80104f() == BoundType.OPEN)) | (iCompare > 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: n */
    boolean m80110n(Object obj) {
        if (!m80106i()) {
            return false;
        }
        int iCompare = this.f86629b.compare(obj, NullnessCasts.m80854a(m80103e()));
        return ((iCompare == 0) & (m80102d() == BoundType.OPEN)) | (iCompare < 0);
    }

    public String toString() {
        String strValueOf = String.valueOf(this.f86629b);
        BoundType boundType = this.f86632f;
        BoundType boundType2 = BoundType.CLOSED;
        char c3 = boundType == boundType2 ? '[' : '(';
        String strValueOf2 = String.valueOf(this.f86630c ? this.f86631d : "-∞");
        String strValueOf3 = String.valueOf(this.f86633g ? this.f86634h : "∞");
        char c4 = this.f86635i == boundType2 ? ']' : ')';
        StringBuilder sb = new StringBuilder(strValueOf.length() + 4 + strValueOf2.length() + strValueOf3.length());
        sb.append(strValueOf);
        sb.append(StringUtils.PROCESS_POSTFIX_DELIMITER);
        sb.append(c3);
        sb.append(strValueOf2);
        sb.append(',');
        sb.append(strValueOf3);
        sb.append(c4);
        return sb.toString();
    }
}
