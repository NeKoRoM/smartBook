package com.kursx.smartbook.reader.span;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import android.widget.TextView;
import com.json.C13832nb;
import com.json.C14170v8;
import com.kursx.smartbook.export.reword.ReWordApi;
import com.kursx.smartbook.p211db.SynchronizationApp;
import com.kursx.smartbook.reader.adapter.ReaderAdapter;
import com.kursx.smartbook.reader.holder.ParagraphConfigurator;
import com.kursx.smartbook.reader.provider.reader_model.p218vm.ReaderVMEvent;
import com.kursx.smartbook.shared.preferences.Colors;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0016\u0018\u0000 G2\u00020\u0001:\u0001HB_\u0012\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\u0004\u0012\u0006\u0010\u000b\u001a\u00020\u0004\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\u0006\u0010\u0010\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\u0006¢\u0006\u0004\b\u001e\u0010\u001fJ\r\u0010 \u001a\u00020\u0006¢\u0006\u0004\b \u0010\u001fR\u0018\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b#\u0010%R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010\u001fR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u0017\u0010\n\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b,\u0010$\u001a\u0004\b!\u0010%R\u0017\u0010\u000b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b \u0010$\u001a\u0004\b&\u0010%R\"\u0010\r\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\u0014\u0010\u0010\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u0010'R\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R \u0010:\u001a\u000e\u0012\u0004\u0012\u000207\u0012\u0004\u0012\u00020\u0017068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u0014\u0010>\u001a\u00020;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\"\u0010C\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b?\u00105\u001a\u0004\b@\u0010A\"\u0004\b,\u0010BR\u0017\u0010F\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bD\u0010$\u001a\u0004\bE\u0010%¨\u0006I"}, m150671d2 = {"Lcom/kursx/smartbook/reader/span/ReaderSpan;", "Landroid/text/style/ClickableSpan;", "Lcom/kursx/smartbook/reader/adapter/ReaderAdapter;", "adapter", "", C14170v8.h.f104147L, "", "word", "Landroid/widget/TextView;", "textView", "offset", "spanStart", "Lcom/kursx/smartbook/reader/span/ReaderSpan$Companion$Type;", "type", "Lcom/kursx/smartbook/export/reword/ReWordApi;", "rewordApi", "language", "", "hasInitialSize", "<init>", "(Lcom/kursx/smartbook/reader/adapter/ReaderAdapter;ILjava/lang/String;Landroid/widget/TextView;IILcom/kursx/smartbook/reader/span/ReaderSpan$Companion$Type;Lcom/kursx/smartbook/export/reword/ReWordApi;Ljava/lang/String;Z)V", "Landroid/view/View;", "widget", "", "onClick", "(Landroid/view/View;)V", "Landroid/text/TextPaint;", "textPaint", "updateDrawState", "(Landroid/text/TextPaint;)V", "a", "()Ljava/lang/String;", "h", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/kursx/smartbook/reader/adapter/ReaderAdapter;", "c", "I", "()I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Ljava/lang/String;", "f", "Landroid/widget/TextView;", "e", "()Landroid/widget/TextView;", "g", "i", "Lcom/kursx/smartbook/reader/span/ReaderSpan$Companion$Type;", "getType", "()Lcom/kursx/smartbook/reader/span/ReaderSpan$Companion$Type;", "setType", "(Lcom/kursx/smartbook/reader/span/ReaderSpan$Companion$Type;)V", "j", CampaignEx.JSON_KEY_AD_K, "Z", "Lkotlin/Function1;", "Lcom/kursx/smartbook/reader/provider/reader_model/vm/ReaderVMEvent;", "l", "Lkotlin/jvm/functions/Function1;", "sendEvent", "Lcom/kursx/smartbook/reader/holder/ParagraphConfigurator;", "m", "Lcom/kursx/smartbook/reader/holder/ParagraphConfigurator;", "paragraphConfigurator", C13832nb.f102296q, "getClicked", "()Z", "(Z)V", "clicked", "o", "getColor", "color", TtmlNode.TAG_P, "Companion", "reader_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public class ReaderSpan extends ClickableSpan {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final ReaderAdapter adapter;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final int position;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final String word;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final TextView textView;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final int offset;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final int spanStart;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private Companion.Type type;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final String language;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final boolean hasInitialSize;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final Function1 sendEvent;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final ParagraphConfigurator paragraphConfigurator;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private boolean clicked;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private final int color;

    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f114120a;

        static {
            int[] iArr = new int[Companion.Type.values().length];
            try {
                iArr[Companion.Type.Translation.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Companion.Type.Strong.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Companion.Type.Emphasis.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Companion.Type.Link.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[Companion.Type.Recommendation.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[Companion.Type.Saved.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[Companion.Type.Learnt.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            f114120a = iArr;
        }
    }

    public ReaderSpan(ReaderAdapter adapter, int i3, String word, TextView textView, int i4, int i5, Companion.Type type, ReWordApi reWordApi, String language, boolean z2) {
        int colorSaved;
        HashMap colors;
        HashMap map;
        Integer num;
        Intrinsics.m151744j(adapter, "adapter");
        Intrinsics.m151744j(word, "word");
        Intrinsics.m151744j(textView, "textView");
        Intrinsics.m151744j(type, "type");
        Intrinsics.m151744j(language, "language");
        this.adapter = adapter;
        this.position = i3;
        this.word = word;
        this.textView = textView;
        this.offset = i4;
        this.spanStart = i5;
        this.type = type;
        this.language = language;
        this.hasInitialSize = z2;
        this.sendEvent = adapter.getSendEvent();
        ParagraphConfigurator paragraphConfigurator = adapter.getParagraphConfigurator();
        this.paragraphConfigurator = paragraphConfigurator;
        if (this.type != Companion.Type.Saved || paragraphConfigurator.getSynchronizationApp() != SynchronizationApp.ReWord.getId() || !paragraphConfigurator.getRewordColors() || reWordApi == null || (colors = reWordApi.getColors()) == null || (map = (HashMap) colors.get(language)) == null || (num = (Integer) map.get(word)) == null) {
            colorSaved = paragraphConfigurator.getColorSaved();
        } else {
            int iIntValue = num.intValue();
            Colors colors2 = paragraphConfigurator.getColors();
            Context context = textView.getContext();
            Intrinsics.m151743i(context, "getContext(...)");
            colorSaved = colors2.m108907l(iIntValue, context);
        }
        this.color = colorSaved;
    }

    public /* synthetic */ ReaderSpan(ReaderAdapter readerAdapter, int i3, String str, TextView textView, int i4, int i5, Companion.Type type, ReWordApi reWordApi, String str2, boolean z2, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this(readerAdapter, i3, str, textView, i4, i5, type, reWordApi, str2, (i6 & 512) != 0 ? false : z2);
    }

    /* JADX INFO: renamed from: a */
    public final String m105882a() {
        return this.word + this.position + "_" + this.spanStart;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getOffset() {
        return this.offset;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final int getPosition() {
        return this.position;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final int getSpanStart() {
        return this.spanStart;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final TextView getTextView() {
        return this.textView;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getWord() {
        return this.word;
    }

    /* JADX INFO: renamed from: g */
    public final void m105888g(boolean z2) {
        this.clicked = z2;
    }

    /* JADX INFO: renamed from: h */
    public final String m105889h() {
        return ReaderSpanKt.m105891a(this.textView, this.spanStart);
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View widget) {
        Intrinsics.m151744j(widget, "widget");
        if (this.type == Companion.Type.Translation || this.word.length() <= 0) {
            return;
        }
        this.textView.clearFocus();
        this.sendEvent.invoke(new ReaderVMEvent.ClickOnWord(this));
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        Typeface typefaceTo;
        int colorTo;
        Intrinsics.m151744j(textPaint, "textPaint");
        if (this.type == Companion.Type.Link || this.clicked) {
            textPaint.setUnderlineText(true);
        }
        Companion.Type type = this.type;
        int[] iArr = WhenMappings.f114120a;
        int i3 = iArr[type.ordinal()];
        if (i3 == 1) {
            typefaceTo = this.paragraphConfigurator.getTypefaceTo();
        } else if (i3 != 2) {
            typefaceTo = i3 != 3 ? this.paragraphConfigurator.m105468y(this.language) : Typeface.create(this.textView.getTypeface(), 2);
        } else {
            typefaceTo = Typeface.create(this.textView.getTypeface(), 1);
        }
        textPaint.setTypeface(typefaceTo);
        int i4 = iArr[this.type.ordinal()];
        if (i4 == 1) {
            colorTo = this.paragraphConfigurator.getColorTo();
        } else if (i4 == 4) {
            colorTo = -16776961;
        } else if (i4 == 5) {
            colorTo = this.paragraphConfigurator.getColorRecommendations();
        } else if (i4 != 6) {
            colorTo = i4 != 7 ? this.paragraphConfigurator.getColorFrom() : this.paragraphConfigurator.getKnownColor();
        } else {
            colorTo = this.color;
        }
        textPaint.setColor(colorTo);
        if (this.paragraphConfigurator.getTextSizePx() == this.paragraphConfigurator.getTranslationSizePx()) {
            return;
        }
        if (this.type == Companion.Type.Translation) {
            if (textPaint.getTextSize() == this.paragraphConfigurator.getTranslationSizePx()) {
                return;
            }
            textPaint.setTextSize(this.paragraphConfigurator.getTranslationSizePx());
        } else {
            if (this.hasInitialSize || textPaint.getTextSize() == this.paragraphConfigurator.getTextSizePx()) {
                return;
            }
            textPaint.setTextSize(this.paragraphConfigurator.getTextSizePx());
        }
    }
}
