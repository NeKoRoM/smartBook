package com.kursx.smartbook.reader.holder;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.app.NotificationCompat;
import com.json.C13832nb;
import com.kursx.smartbook.colors.ColorPreferences;
import com.kursx.smartbook.common.ContextExtensionsKt;
import com.kursx.smartbook.p211db.SynchronizationApp;
import com.kursx.smartbook.p211db.book.ChapterModel;
import com.kursx.smartbook.prefs.AdvancedPreferences;
import com.kursx.smartbook.prefs.KeyValue;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.prefs.SBKey;
import com.kursx.smartbook.reader.R;
import com.kursx.smartbook.shared.ABTesting;
import com.kursx.smartbook.shared.Alignment;
import com.kursx.smartbook.shared.DisplayManager;
import com.kursx.smartbook.shared.IFonts;
import com.kursx.smartbook.shared.ParagraphUtil;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import com.kursx.smartbook.shared.preferences.Colors;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b)\n\u0002\u0010\u0007\n\u0002\b\u001b\u0018\u0000 r2\u00020\u0001:\u0001sB;\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0014J5\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u001d\u0010!\u001a\u00020\u001b2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u001e¢\u0006\u0004\b!\u0010\"R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010-R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010.R\u0017\u00104\u001a\u00020/8\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R\u0017\u00109\u001a\u00020\u00198\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108R\u0017\u0010>\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=R\"\u0010C\u001a\u00020/8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b?\u00101\u001a\u0004\b@\u00103\"\u0004\bA\u0010BR\"\u0010G\u001a\u00020/8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bD\u00101\u001a\u0004\bE\u00103\"\u0004\bF\u0010BR\u0017\u0010H\u001a\u00020/8\u0006¢\u0006\f\n\u0004\bE\u00101\u001a\u0004\bD\u00103R\"\u0010K\u001a\u00020/8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b@\u00101\u001a\u0004\bI\u00103\"\u0004\bJ\u0010BR\"\u0010N\u001a\u00020/8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bI\u00101\u001a\u0004\bL\u00103\"\u0004\bM\u0010BR\"\u0010Q\u001a\u00020/8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b+\u00101\u001a\u0004\bO\u00103\"\u0004\bP\u0010BR\"\u0010T\u001a\u00020/8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bR\u00101\u001a\u0004\b5\u00103\"\u0004\bS\u0010BR\"\u0010V\u001a\u00020/8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bO\u00101\u001a\u0004\b:\u00103\"\u0004\bU\u0010BR\u0017\u0010W\u001a\u00020/8\u0006¢\u0006\f\n\u0004\b7\u00101\u001a\u0004\b0\u00103R\u0017\u0010X\u001a\u00020/8\u0006¢\u0006\f\n\u0004\b2\u00101\u001a\u0004\bR\u00103R\"\u0010_\u001a\u00020Y8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bZ\u0010[\u001a\u0004\bZ\u0010\\\"\u0004\b]\u0010^R\"\u0010c\u001a\u00020/8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b`\u00101\u001a\u0004\ba\u00103\"\u0004\bb\u0010BR\"\u0010f\u001a\u00020Y8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bd\u0010[\u001a\u0004\b`\u0010\\\"\u0004\be\u0010^R\"\u0010i\u001a\u00020/8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b<\u00101\u001a\u0004\bg\u00103\"\u0004\bh\u0010BR\u0017\u0010k\u001a\u00020/8\u0006¢\u0006\f\n\u0004\bP\u00101\u001a\u0004\bj\u00103R\u0018\u0010m\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bl\u0010;R\u001b\u0010o\u001a\u00020\u00128FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010n\u001a\u0004\b?\u0010=R\u001b\u0010q\u001a\u00020\u00128FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bp\u0010n\u001a\u0004\bd\u0010=¨\u0006t"}, m150671d2 = {"Lcom/kursx/smartbook/reader/holder/ParagraphConfigurator;", "", "Landroid/content/Context;", "context", "Lcom/kursx/smartbook/prefs/Preferences;", "prefs", "Lcom/kursx/smartbook/shared/preferences/Colors;", "colors", "Lcom/kursx/smartbook/shared/ABTesting;", "abTesting", "Lcom/kursx/smartbook/shared/IFonts;", "fonts", "Lcom/kursx/smartbook/colors/ColorPreferences;", "colorPreferences", "<init>", "(Landroid/content/Context;Lcom/kursx/smartbook/prefs/Preferences;Lcom/kursx/smartbook/shared/preferences/Colors;Lcom/kursx/smartbook/shared/ABTesting;Lcom/kursx/smartbook/shared/IFonts;Lcom/kursx/smartbook/colors/ColorPreferences;)V", "", "language", "Landroid/graphics/Typeface;", "y", "(Ljava/lang/String;)Landroid/graphics/Typeface;", "Lcom/kursx/smartbook/db/book/ChapterModel;", "chapterModel", "Lcom/kursx/smartbook/reader/holder/ParagraphLayout;", "holder", "", "line", "", "e", "(Lcom/kursx/smartbook/db/book/ChapterModel;Ljava/lang/String;Lcom/kursx/smartbook/reader/holder/ParagraphLayout;ZLandroid/content/Context;)V", "Landroid/widget/TextView;", "en", "ru", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroid/widget/TextView;Landroid/widget/TextView;)V", "a", "Landroid/content/Context;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/kursx/smartbook/prefs/Preferences;", "getPrefs", "()Lcom/kursx/smartbook/prefs/Preferences;", "c", "Lcom/kursx/smartbook/shared/preferences/Colors;", C13832nb.f102296q, "()Lcom/kursx/smartbook/shared/preferences/Colors;", "Lcom/kursx/smartbook/shared/ABTesting;", "Lcom/kursx/smartbook/shared/IFonts;", "", "f", "I", "r", "()I", "synchronizationApp", "g", "Z", CampaignEx.JSON_KEY_AD_Q, "()Z", "rewordColors", "h", "Landroid/graphics/Typeface;", "v", "()Landroid/graphics/Typeface;", "typefaceTo", "i", "l", "setColorSaved", "(I)V", "colorSaved", "j", CampaignEx.JSON_KEY_AD_K, "setColorRecommendations", "colorRecommendations", "colorFrom", "m", "setColorTo", "colorTo", "getButtonsColor", "setButtonsColor", "buttonsColor", TtmlNode.TAG_P, "w", "knownColor", "o", "setBionicColor", "bionicColor", "setBionicTranslation", "bionicTranslation", TtmlNode.ATTR_TTS_BACKGROUND_COLOR, "highlightColor", "", "s", "F", "()F", "setTextSizePx", "(F)V", "textSizePx", "t", "getTranslationSize", "setTranslationSize", "translationSize", "u", "setTranslationSizePx", "translationSizePx", "getButtonsSize", "setButtonsSize", "buttonsSize", "getSpacing", "spacing", "x", "typefaceFrom", "Lkotlin/Lazy;", "bionicTypeface", "z", "translationTypeFace", "A", "Companion", "reader_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class ParagraphConfigurator {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Preferences prefs;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Colors colors;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final ABTesting abTesting;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final IFonts fonts;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final int synchronizationApp;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final boolean rewordColors;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final Typeface typefaceTo;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private int colorSaved;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private int colorRecommendations;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final int colorFrom;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private int colorTo;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private int buttonsColor;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private int knownColor;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private int bionicColor;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private int bionicTranslation;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private final int backgroundColor;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private final int highlightColor;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private float textSizePx;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private int translationSize;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    private float translationSizePx;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    private int buttonsSize;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    private final int spacing;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    private Typeface typefaceFrom;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    private final Lazy bionicTypeface;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    private final Lazy translationTypeFace;

    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J7\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m150671d2 = {"Lcom/kursx/smartbook/reader/holder/ParagraphConfigurator$Companion;", "", "<init>", "()V", "Landroid/widget/ImageView;", "translate", "bookmark", "play", "Landroid/widget/ProgressBar;", NotificationCompat.CATEGORY_PROGRESS, "", "color", "", "a", "(Landroid/widget/ImageView;Landroid/widget/ImageView;Landroid/widget/ImageView;Landroid/widget/ProgressBar;I)V", "reader_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final void m105469a(ImageView translate, ImageView bookmark, ImageView play, ProgressBar progress, int color) {
            Drawable indeterminateDrawable;
            Intrinsics.m151744j(translate, "translate");
            Intrinsics.m151744j(bookmark, "bookmark");
            Intrinsics.m151744j(play, "play");
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            play.setColorFilter(color, mode);
            translate.setColorFilter(color, mode);
            bookmark.setColorFilter(color, mode);
            if (progress == null || (indeterminateDrawable = progress.getIndeterminateDrawable()) == null) {
                return;
            }
            indeterminateDrawable.setColorFilter(new PorterDuffColorFilter(color, mode));
        }
    }

    public ParagraphConfigurator(Context context, Preferences prefs, Colors colors, ABTesting abTesting, IFonts fonts, ColorPreferences colorPreferences) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(prefs, "prefs");
        Intrinsics.m151744j(colors, "colors");
        Intrinsics.m151744j(abTesting, "abTesting");
        Intrinsics.m151744j(fonts, "fonts");
        Intrinsics.m151744j(colorPreferences, "colorPreferences");
        this.context = context;
        this.prefs = prefs;
        this.colors = colors;
        this.abTesting = abTesting;
        this.fonts = fonts;
        this.synchronizationApp = prefs.m104944e(SBKey.SYNCHRONIZATION.f112724c, SynchronizationApp.SmartBook.getId());
        KeyValue.Companion companion = KeyValue.INSTANCE;
        this.rewordColors = prefs.m104949j(companion.m104906f());
        this.typefaceTo = fonts.mo107258c();
        this.colorSaved = colors.m108904i(context);
        this.colorRecommendations = colors.m108903h(context);
        this.colorFrom = colors.m108900d(context);
        this.colorTo = colors.m108905j(context);
        this.buttonsColor = colors.m108899c(context);
        this.knownColor = colorPreferences.m101011c(ContextExtensionsKt.m101029a(context));
        this.bionicColor = colors.m108897a(context);
        this.bionicTranslation = colors.m108898b(context);
        this.backgroundColor = colors.m108902g(context);
        this.highlightColor = colors.m108901e(context);
        int iM108128k = abTesting.m108128k();
        this.translationSize = iM108128k;
        this.translationSizePx = DisplayManager.f117298a.m108242d(iM108128k);
        this.buttonsSize = abTesting.m108118a();
        this.spacing = prefs.m104943d(companion.m104919s());
        this.bionicTypeface = LazyKt.m150666b(new Function0() { // from class: com.kursx.smartbook.reader.holder.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ParagraphConfigurator.m105446c(this.f113553b);
            }
        });
        this.translationTypeFace = LazyKt.m150666b(new Function0() { // from class: com.kursx.smartbook.reader.holder.d
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ParagraphConfigurator.m105447x(this.f113554b);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final Typeface m105446c(ParagraphConfigurator paragraphConfigurator) {
        return paragraphConfigurator.fonts.mo107256a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: x */
    public static final Typeface m105447x(ParagraphConfigurator paragraphConfigurator) {
        return paragraphConfigurator.fonts.mo107258c();
    }

    /* JADX INFO: renamed from: d */
    public final void m105448d(TextView en, TextView ru2) {
        Intrinsics.m151744j(en, "en");
        Intrinsics.m151744j(ru2, "ru");
        Preferences preferences = this.prefs;
        SBKey.SETTINGS_ALIGNMENT settings_alignment = SBKey.SETTINGS_ALIGNMENT.f112670c;
        Alignment alignment = Alignment.Left;
        int iM104944e = preferences.m104944e(settings_alignment, alignment.getIndex());
        if (iM104944e == alignment.getIndex()) {
            en.setGravity(3);
            ru2.setGravity(3);
            return;
        }
        if (iM104944e == Alignment.Center.getIndex()) {
            en.setGravity(1);
            ru2.setGravity(1);
        } else if (iM104944e == Alignment.Right.getIndex()) {
            en.setGravity(5);
            ru2.setGravity(5);
        } else if (iM104944e == Alignment.Justify.getIndex()) {
            en.setJustificationMode(1);
            ru2.setJustificationMode(1);
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m105449e(ChapterModel chapterModel, String language, ParagraphLayout holder, boolean line, Context context) {
        Intrinsics.m151744j(chapterModel, "chapterModel");
        Intrinsics.m151744j(language, "language");
        Intrinsics.m151744j(holder, "holder");
        Intrinsics.m151744j(context, "context");
        String filename = chapterModel.getBookEntity().getFilename();
        this.colorTo = this.colors.m108905j(context);
        this.buttonsColor = this.colors.m108899c(context);
        this.colorSaved = this.colors.m108904i(context);
        this.colorRecommendations = this.colors.m108903h(context);
        int iM108127j = this.abTesting.m108127j(language);
        DisplayManager displayManager = DisplayManager.f117298a;
        float f3 = iM108127j;
        this.textSizePx = displayManager.m108242d(f3);
        Typeface typefaceM105468y = m105468y(language);
        holder.getEn().setLineSpacing(TypedValue.applyDimension(1, this.spacing, holder.getEn().getResources().getDisplayMetrics()), 1.0f);
        holder.getRu().setLineSpacing(TypedValue.applyDimension(1, this.spacing, holder.getRu().getResources().getDisplayMetrics()), 1.0f);
        holder.getEn().setTextColor(this.colorFrom);
        holder.getEn().setTextSize(f3);
        holder.getEn().setTypeface(typefaceM105468y);
        holder.getRu().setTextColor(this.colorTo);
        holder.getRu().setTextSize(this.translationSize);
        holder.getRu().setTypeface(this.typefaceTo);
        INSTANCE.m105469a(holder.getTranslate(), holder.getBookmark(), holder.getPlaySource(), holder.getProgress(), this.buttonsColor);
        holder.getPlayTranslation().setColorFilter(this.colorTo, PorterDuff.Mode.SRC_IN);
        if (line) {
            holder.getLine().setBackgroundColor(this.colorFrom);
            holder.getDivider().setBackgroundColor(this.colorFrom);
        } else {
            ViewExtensionsKt.m108795p(holder.getLine());
            ViewExtensionsKt.m108795p(holder.getDivider());
        }
        holder.getBookmarkLine().setBackgroundColor(this.buttonsColor);
        if (new AdvancedPreferences(this.prefs, filename).m104866j()) {
            ViewExtensionsKt.m108795p(holder.getDivider());
        }
        int iM108239a = displayManager.m108239a(this.buttonsSize);
        ParagraphUtil paragraphUtil = ParagraphUtil.f117368a;
        paragraphUtil.m108366c(holder.getEn(), this.prefs);
        ImageView imageViewM105538g = holder.getBookmark();
        AppCompatImageView appCompatImageViewM105549r = holder.getTranslate();
        AppCompatImageView appCompatImageViewM105551t = holder.getTranslator();
        ProgressBar progressBarM105546o = holder.getProgress();
        ImageView imageViewM105544m = holder.getPlaySource();
        ImageView imageViewM105545n = holder.getPlayTranslation();
        View viewFindViewById = holder.itemView.findViewById(R.id.f112830g0);
        Intrinsics.m151743i(viewFindViewById, "findViewById(...)");
        View viewFindViewById2 = holder.itemView.findViewById(R.id.f112845q);
        Intrinsics.m151743i(viewFindViewById2, "findViewById(...)");
        paragraphUtil.m108365b(imageViewM105538g, appCompatImageViewM105549r, appCompatImageViewM105551t, progressBarM105546o, imageViewM105544m, imageViewM105545n, viewFindViewById, viewFindViewById2, iM108239a);
        View viewM105539h = holder.getBookmarkLine();
        ImageView imageViewM105538g2 = holder.getBookmark();
        AppCompatImageView appCompatImageViewM105549r2 = holder.getTranslate();
        ImageView imageViewM105544m2 = holder.getPlaySource();
        ImageView imageViewM105545n2 = holder.getPlayTranslation();
        boolean zM101405g = chapterModel.m101405g();
        boolean z2 = !this.prefs.m104949j(this.abTesting.m108125h(filename, Boolean.valueOf(chapterModel.m101405g())));
        View viewFindViewById3 = holder.itemView.findViewById(R.id.f112830g0);
        Intrinsics.m151743i(viewFindViewById3, "findViewById(...)");
        View viewFindViewById4 = holder.itemView.findViewById(R.id.f112845q);
        Intrinsics.m151743i(viewFindViewById4, "findViewById(...)");
        paragraphUtil.m108364a(filename, viewM105539h, imageViewM105538g2, appCompatImageViewM105549r2, imageViewM105544m2, imageViewM105545n2, zM101405g, z2, viewFindViewById3, viewFindViewById4, this.prefs);
        m105448d(holder.getEn(), holder.getRu());
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final int getBackgroundColor() {
        return this.backgroundColor;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final int getBionicColor() {
        return this.bionicColor;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final int getBionicTranslation() {
        return this.bionicTranslation;
    }

    /* JADX INFO: renamed from: i */
    public final Typeface m105453i() {
        return (Typeface) this.bionicTypeface.getValue();
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final int getColorFrom() {
        return this.colorFrom;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final int getColorRecommendations() {
        return this.colorRecommendations;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final int getColorSaved() {
        return this.colorSaved;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final int getColorTo() {
        return this.colorTo;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final Colors getColors() {
        return this.colors;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final int getHighlightColor() {
        return this.highlightColor;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final int getKnownColor() {
        return this.knownColor;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final boolean getRewordColors() {
        return this.rewordColors;
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public final int getSynchronizationApp() {
        return this.synchronizationApp;
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public final float getTextSizePx() {
        return this.textSizePx;
    }

    /* JADX INFO: renamed from: t, reason: from getter */
    public final float getTranslationSizePx() {
        return this.translationSizePx;
    }

    /* JADX INFO: renamed from: u */
    public final Typeface m105465u() {
        return (Typeface) this.translationTypeFace.getValue();
    }

    /* JADX INFO: renamed from: v, reason: from getter */
    public final Typeface getTypefaceTo() {
        return this.typefaceTo;
    }

    /* JADX INFO: renamed from: w */
    public final void m105467w(int i3) {
        this.knownColor = i3;
    }

    /* JADX INFO: renamed from: y */
    public final Typeface m105468y(String language) {
        Intrinsics.m151744j(language, "language");
        if (this.typefaceFrom == null) {
            this.typefaceFrom = this.fonts.mo107257b(language);
        }
        Typeface typeface = this.typefaceFrom;
        Intrinsics.m151741g(typeface);
        return typeface;
    }
}
