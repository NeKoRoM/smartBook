package org.jose4j.jwa;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import org.jose4j.lang.InvalidAlgorithmException;

/* JADX INFO: loaded from: classes5.dex */
public class AlgorithmConstraints {

    /* JADX INFO: renamed from: c */
    public static final AlgorithmConstraints f186331c;

    /* JADX INFO: renamed from: d */
    public static final AlgorithmConstraints f186332d;

    /* JADX INFO: renamed from: e */
    public static final AlgorithmConstraints f186333e;

    /* JADX INFO: renamed from: a */
    private final ConstraintType f186334a;

    /* JADX INFO: renamed from: b */
    private final Set f186335b;

    /* JADX INFO: renamed from: org.jose4j.jwa.AlgorithmConstraints$1 */
    /* JADX INFO: loaded from: classes6.dex */
    static /* synthetic */ class C257991 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f186336a;

        static {
            int[] iArr = new int[ConstraintType.values().length];
            f186336a = iArr;
            try {
                iArr[ConstraintType.PERMIT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f186336a[ConstraintType.WHITELIST.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f186336a[ConstraintType.BLOCK.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f186336a[ConstraintType.BLACKLIST.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    public enum ConstraintType {
        WHITELIST,
        BLACKLIST,
        PERMIT,
        BLOCK
    }

    static {
        ConstraintType constraintType = ConstraintType.BLOCK;
        f186331c = new AlgorithmConstraints(constraintType, new String[0]);
        f186332d = new AlgorithmConstraints(constraintType, "none");
        f186333e = new AlgorithmConstraints(ConstraintType.PERMIT, "none");
    }

    public AlgorithmConstraints(ConstraintType constraintType, String... strArr) {
        if (constraintType == null) {
            throw new NullPointerException("ConstraintType cannot be null");
        }
        this.f186334a = constraintType;
        this.f186335b = new HashSet(Arrays.asList(strArr));
    }

    /* JADX INFO: renamed from: a */
    public void m163895a(String str) throws InvalidAlgorithmException {
        int i3 = C257991.f186336a[this.f186334a.ordinal()];
        if (i3 == 1 || i3 == 2) {
            if (this.f186335b.contains(str)) {
                return;
            }
            throw new InvalidAlgorithmException("'" + str + "' is not a permitted algorithm.");
        }
        if ((i3 == 3 || i3 == 4) && this.f186335b.contains(str)) {
            throw new InvalidAlgorithmException("'" + str + "' is a blocked algorithm.");
        }
    }
}
