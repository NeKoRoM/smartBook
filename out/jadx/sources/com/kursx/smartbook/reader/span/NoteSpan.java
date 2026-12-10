package com.kursx.smartbook.reader.span;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;
import com.json.C14170v8;
import com.kursx.fb2.Body;
import com.kursx.fb2.FictionBook;
import com.kursx.fb2.Section;
import com.kursx.fb2.fonts.C14348A;
import com.kursx.smartbook.export.reword.ReWordApi;
import com.kursx.smartbook.reader.adapter.ReaderAdapter;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000f\u0018\u00002\u00020\u0001B]\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\n\u0010\t\u001a\u0006\u0012\u0002\b\u00030\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\u0006\u0010\u0012\u001a\u00020\f\u0012\u0006\u0010\u0013\u001a\u00020\n¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&¨\u0006'"}, m150671d2 = {"Lcom/kursx/smartbook/reader/span/NoteSpan;", "Lcom/kursx/smartbook/reader/span/ReaderSpan;", "Lcom/kursx/fb2/fonts/A;", "a", "Lcom/kursx/fb2/FictionBook;", "fictionBook", "Landroid/content/Context;", "context", "Lcom/kursx/smartbook/reader/adapter/ReaderAdapter;", "adapter", "", C14170v8.h.f104147L, "", "word", "Landroid/widget/TextView;", "textView", "Lcom/kursx/smartbook/export/reword/ReWordApi;", "rewordDao", "language", "offset", "<init>", "(Lcom/kursx/fb2/fonts/A;Lcom/kursx/fb2/FictionBook;Landroid/content/Context;Lcom/kursx/smartbook/reader/adapter/ReaderAdapter;ILjava/lang/String;Landroid/widget/TextView;Lcom/kursx/smartbook/export/reword/ReWordApi;Ljava/lang/String;I)V", "Landroid/view/View;", "widget", "", "onClick", "(Landroid/view/View;)V", CampaignEx.JSON_KEY_AD_Q, "Lcom/kursx/fb2/fonts/A;", "getA", "()Lcom/kursx/fb2/fonts/A;", "r", "Lcom/kursx/fb2/FictionBook;", "getFictionBook", "()Lcom/kursx/fb2/FictionBook;", "s", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "reader_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class NoteSpan extends ReaderSpan {

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private final C14348A a;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private final FictionBook fictionBook;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private final Context context;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NoteSpan(C14348A a3, FictionBook fictionBook, Context context, ReaderAdapter adapter, int i3, String word, TextView textView, ReWordApi reWordApi, String language, int i4) {
        super(adapter, i3, word, textView, a3.m99331b(), i4, ReaderSpan.Companion.Type.Link, reWordApi, language, false, 512, null);
        Intrinsics.m151744j(a3, "a");
        Intrinsics.m151744j(fictionBook, "fictionBook");
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adapter, "adapter");
        Intrinsics.m151744j(word, "word");
        Intrinsics.m151744j(textView, "textView");
        Intrinsics.m151744j(language, "language");
        this.a = a3;
        this.fictionBook = fictionBook;
        this.context = context;
    }

    @Override // com.kursx.smartbook.reader.span.ReaderSpan, android.text.style.ClickableSpan
    public void onClick(View widget) {
        ArrayList arrayListM99281a;
        Object next;
        String strM99315j;
        String strM99327c;
        Intrinsics.m151744j(widget, "widget");
        Body bodyM99294g = this.fictionBook.m99294g();
        if (bodyM99294g == null || (arrayListM99281a = bodyM99294g.m99281a()) == null) {
            return;
        }
        Iterator it = arrayListM99281a.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            strM99315j = ((Section) next).m99315j();
            strM99327c = this.a.m99327c();
            Intrinsics.m151743i(strM99327c, "getLink(...)");
        } while (!Intrinsics.m151739e(strM99315j, StringsKt.m157963J(strM99327c, "#", "", false, 4, null)));
        Section section = (Section) next;
        if (section != null) {
            Toast.makeText(this.context, section.mo99277a(), 1).show();
        }
    }
}
