package ru.yoomoney.sdk.kassa.payments.utils;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.text.style.URLSpan;
import android.view.View;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import ru.yoomoney.sdk.kassa.payments.p472ui.color.InMemoryColorSchemeRepository;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.utils.k */
/* JADX INFO: loaded from: classes4.dex */
public final class C27876k extends ClickableSpan {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Function1 f194151b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ URLSpan f194152c;

    public C27876k(Function1 function1, URLSpan uRLSpan) {
        this.f194151b = function1;
        this.f194152c = uRLSpan;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        Intrinsics.m151744j(view, "view");
        Function1 function1 = this.f194151b;
        String url = this.f194152c.getURL();
        Intrinsics.m151743i(url, "span.url");
        function1.invoke(url);
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        Intrinsics.m151744j(textPaint, "textPaint");
        super.updateDrawState(textPaint);
        textPaint.setColor(InMemoryColorSchemeRepository.INSTANCE.getColorScheme().getPrimaryColor());
        textPaint.setUnderlineText(false);
    }
}
