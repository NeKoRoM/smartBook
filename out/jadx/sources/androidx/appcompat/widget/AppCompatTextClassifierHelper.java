package androidx.appcompat.widget;

import android.view.textclassifier.TextClassificationManager;
import android.view.textclassifier.TextClassifier;
import android.widget.TextView;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.core.util.Preconditions;

/* JADX INFO: loaded from: classes3.dex */
final class AppCompatTextClassifierHelper {

    /* JADX INFO: renamed from: a */
    private TextView f3173a;

    /* JADX INFO: renamed from: b */
    private TextClassifier f3174b;

    /* JADX INFO: loaded from: classes12.dex */
    @RequiresApi
    private static final class Api26Impl {
        @NonNull
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static TextClassifier m1455a(@NonNull TextView textView) {
            TextClassificationManager textClassificationManager = (TextClassificationManager) textView.getContext().getSystemService(TextClassificationManager.class);
            return textClassificationManager != null ? textClassificationManager.getTextClassifier() : TextClassifier.NO_OP;
        }
    }

    AppCompatTextClassifierHelper(TextView textView) {
        this.f3173a = (TextView) Preconditions.m27670h(textView);
    }

    /* JADX INFO: renamed from: a */
    public TextClassifier m1453a() {
        TextClassifier textClassifier = this.f3174b;
        return textClassifier == null ? Api26Impl.m1455a(this.f3173a) : textClassifier;
    }

    /* JADX INFO: renamed from: b */
    public void m1454b(TextClassifier textClassifier) {
        this.f3174b = textClassifier;
    }
}
