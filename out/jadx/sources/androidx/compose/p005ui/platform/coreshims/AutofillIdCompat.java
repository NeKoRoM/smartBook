package androidx.compose.p005ui.platform.coreshims;

import android.view.autofill.AutofillId;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes13.dex */
@RestrictTo
public class AutofillIdCompat {

    /* JADX INFO: renamed from: a */
    private final Object f29416a;

    private AutofillIdCompat(AutofillId autofillId) {
        this.f29416a = autofillId;
    }

    /* JADX INFO: renamed from: b */
    public static AutofillIdCompat m21506b(AutofillId autofillId) {
        return new AutofillIdCompat(autofillId);
    }

    /* JADX INFO: renamed from: a */
    public AutofillId m21507a() {
        return AbstractC1702a.m21544a(this.f29416a);
    }
}
