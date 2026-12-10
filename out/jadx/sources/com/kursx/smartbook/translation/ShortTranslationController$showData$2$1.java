package com.kursx.smartbook.translation;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import android.widget.TextView;
import com.kursx.smartbook.entities.Translator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\t"}, m150671d2 = {"com/kursx/smartbook/translation/ShortTranslationController$showData$2$1", "Landroid/text/style/ClickableSpan;", "onClick", "", "widget", "Landroid/view/View;", "updateDrawState", "ds", "Landroid/text/TextPaint;", "translation_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class ShortTranslationController$showData$2$1 extends ClickableSpan {

    /* JADX INFO: renamed from: b */
    final /* synthetic */ ShortTranslationController f119909b;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ Translator f119910c;

    /* JADX INFO: renamed from: d */
    final /* synthetic */ String f119911d;

    /* JADX INFO: renamed from: f */
    final /* synthetic */ String f119912f;

    ShortTranslationController$showData$2$1(ShortTranslationController shortTranslationController, Translator translator, String str, String str2) {
        this.f119909b = shortTranslationController;
        this.f119910c = translator;
        this.f119911d = str;
        this.f119912f = str2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final void m110080b(ShortTranslationController shortTranslationController, Translator translator, String str, String str2) {
        shortTranslationController.startTranslation.mo2346z(translator, str, str2, null);
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View widget) {
        Intrinsics.m151744j(widget, "widget");
        TextView wordLabel = this.f119909b.getWordLabel();
        final ShortTranslationController shortTranslationController = this.f119909b;
        final Translator translator = this.f119910c;
        final String str = this.f119911d;
        final String str2 = this.f119912f;
        wordLabel.post(new Runnable() { // from class: com.kursx.smartbook.translation.p
            @Override // java.lang.Runnable
            public final void run() {
                ShortTranslationController$showData$2$1.m110080b(shortTranslationController, translator, str, str2);
            }
        });
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint ds) {
        Intrinsics.m151744j(ds, "ds");
        ds.setColor(this.f119909b.getWordLabel().getCurrentTextColor());
        ds.setUnderlineText(true);
    }
}
