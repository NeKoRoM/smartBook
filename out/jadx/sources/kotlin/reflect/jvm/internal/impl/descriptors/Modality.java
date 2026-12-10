package kotlin.reflect.jvm.internal.impl.descriptors;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes8.dex */
public enum Modality {
    FINAL,
    SEALED,
    OPEN,
    ABSTRACT;


    /* JADX INFO: renamed from: b */
    public static final Companion f176765b = new Companion(null);

    /* JADX INFO: loaded from: classes13.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final Modality m152769a(boolean z2, boolean z3, boolean z4) {
            if (z2) {
                return Modality.SEALED;
            }
            if (z3) {
                return Modality.ABSTRACT;
            }
            return z4 ? Modality.OPEN : Modality.FINAL;
        }
    }
}
