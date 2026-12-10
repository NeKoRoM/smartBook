package androidx.compose.p005ui;

/* JADX INFO: renamed from: androidx.compose.ui.a */
/* JADX INFO: loaded from: classes7.dex */
public abstract /* synthetic */ class AbstractC1435a {
    /* JADX INFO: renamed from: a */
    public static Modifier m16988a(Modifier modifier, Modifier modifier2) {
        return modifier2 == Modifier.INSTANCE ? modifier : new CombinedModifier(modifier, modifier2);
    }
}
