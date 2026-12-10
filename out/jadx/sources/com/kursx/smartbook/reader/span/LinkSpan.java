package com.kursx.smartbook.reader.span;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import android.widget.TextView;
import com.json.C14170v8;
import com.kursx.fb2.fonts.C14348A;
import com.kursx.smartbook.export.reword.ReWordApi;
import com.kursx.smartbook.reader.adapter.ReaderAdapter;
import com.kursx.smartbook.shared.Util;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\u000e\u001a\u00020\b\u0012\u0006\u0010\u000f\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m150671d2 = {"Lcom/kursx/smartbook/reader/span/LinkSpan;", "Lcom/kursx/smartbook/reader/span/ReaderSpan;", "Lcom/kursx/fb2/fonts/A;", "a", "Lcom/kursx/smartbook/reader/adapter/ReaderAdapter;", "adapter", "", C14170v8.h.f104147L, "", "word", "Landroid/widget/TextView;", "textView", "Lcom/kursx/smartbook/export/reword/ReWordApi;", "rewordDao", "language", "offset", "<init>", "(Lcom/kursx/fb2/fonts/A;Lcom/kursx/smartbook/reader/adapter/ReaderAdapter;ILjava/lang/String;Landroid/widget/TextView;Lcom/kursx/smartbook/export/reword/ReWordApi;Ljava/lang/String;I)V", "Landroid/view/View;", "widget", "", "onClick", "(Landroid/view/View;)V", CampaignEx.JSON_KEY_AD_Q, "Lcom/kursx/fb2/fonts/A;", "getA", "()Lcom/kursx/fb2/fonts/A;", "reader_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class LinkSpan extends ReaderSpan {

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private final C14348A a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LinkSpan(C14348A a3, ReaderAdapter adapter, int i3, String word, TextView textView, ReWordApi reWordApi, String language, int i4) {
        super(adapter, i3, word, textView, a3.m99331b(), i4, ReaderSpan.Companion.Type.Link, reWordApi, language, false, 512, null);
        Intrinsics.m151744j(a3, "a");
        Intrinsics.m151744j(adapter, "adapter");
        Intrinsics.m151744j(word, "word");
        Intrinsics.m151744j(textView, "textView");
        Intrinsics.m151744j(language, "language");
        this.a = a3;
    }

    @Override // com.kursx.smartbook.reader.span.ReaderSpan, android.text.style.ClickableSpan
    public void onClick(View widget) {
        Intrinsics.m151744j(widget, "widget");
        Util util = Util.f118038a;
        Context context = getTextView().getContext();
        Intrinsics.m151743i(context, "getContext(...)");
        String strM99327c = this.a.m99327c();
        Intrinsics.m151743i(strM99327c, "getLink(...)");
        util.m108595j(context, Uri.parse(strM99327c));
    }
}
