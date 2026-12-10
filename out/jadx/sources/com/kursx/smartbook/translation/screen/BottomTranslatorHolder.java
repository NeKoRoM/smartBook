package com.kursx.smartbook.translation.screen;

import android.graphics.Typeface;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.json.C13832nb;
import com.kursx.smartbook.common.UserDto;
import com.kursx.smartbook.entities.Translator;
import com.kursx.smartbook.shared.DateTime;
import com.kursx.smartbook.shared.EncrDataImpl;
import com.kursx.smartbook.shared.LoggerKt;
import com.kursx.smartbook.shared.Product;
import com.kursx.smartbook.shared.Profile;
import com.kursx.smartbook.shared.PurchasesChecker;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import com.kursx.smartbook.shared.preferences.Colors;
import com.kursx.smartbook.strings.StringRes;
import com.kursx.smartbook.strings.StringResKt;
import com.kursx.smartbook.translation.R;
import com.kursx.smartbook.translation.TranslatorExtensionsKt;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\u0010\u001a\u00020\u000f2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u0004¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001f\u0010#\u001a\n \u001e*\u0004\u0018\u00010\u001d0\u001d8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u001f\u0010)\u001a\n \u001e*\u0004\u0018\u00010$0$8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u001f\u0010/\u001a\n \u001e*\u0004\u0018\u00010*0*8\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.¨\u00060"}, m150671d2 = {"Lcom/kursx/smartbook/translation/screen/BottomTranslatorHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/ViewGroup;", "parent", "", "showBorders", "Lcom/kursx/smartbook/shared/preferences/Colors;", "colors", "Lcom/kursx/smartbook/shared/PurchasesChecker;", "purchasesChecker", "<init>", "(Landroid/view/ViewGroup;ZLcom/kursx/smartbook/shared/preferences/Colors;Lcom/kursx/smartbook/shared/PurchasesChecker;)V", "Lcom/kursx/smartbook/entities/Translator;", "translator", "currentTranslator", "", "f", "(Lcom/kursx/smartbook/entities/Translator;Lcom/kursx/smartbook/entities/Translator;)V", "g", "()V", "hide", "h", "(Z)V", "l", "Z", "m", "Lcom/kursx/smartbook/shared/preferences/Colors;", C13832nb.f102296q, "Lcom/kursx/smartbook/shared/PurchasesChecker;", "Landroidx/appcompat/widget/AppCompatImageView;", "kotlin.jvm.PlatformType", "o", "Landroidx/appcompat/widget/AppCompatImageView;", "getImage", "()Landroidx/appcompat/widget/AppCompatImageView;", "image", "Landroid/widget/ProgressBar;", TtmlNode.TAG_P, "Landroid/widget/ProgressBar;", "getProgress", "()Landroid/widget/ProgressBar;", NotificationCompat.CATEGORY_PROGRESS, "Landroid/widget/TextView;", CampaignEx.JSON_KEY_AD_Q, "Landroid/widget/TextView;", "getText", "()Landroid/widget/TextView;", "text", "translation_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class BottomTranslatorHolder extends RecyclerView.ViewHolder {

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final boolean showBorders;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final Colors colors;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final PurchasesChecker purchasesChecker;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private final AppCompatImageView image;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private final ProgressBar progress;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private final TextView text;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BottomTranslatorHolder(ViewGroup parent, boolean z2, Colors colors, PurchasesChecker purchasesChecker) {
        super(ViewExtensionsKt.m108794o(parent, R.layout.f119848e));
        Intrinsics.m151744j(parent, "parent");
        Intrinsics.m151744j(colors, "colors");
        Intrinsics.m151744j(purchasesChecker, "purchasesChecker");
        this.showBorders = z2;
        this.colors = colors;
        this.purchasesChecker = purchasesChecker;
        this.image = (AppCompatImageView) this.itemView.findViewById(R.id.f119836x);
        this.progress = (ProgressBar) this.itemView.findViewById(R.id.f119755H);
        this.text = (TextView) this.itemView.findViewById(R.id.f119807i0);
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0124  */
    /* JADX WARN: Code duplicated, block: B:41:0x0128  */
    /* JADX INFO: renamed from: f */
    public final void m110610f(Translator translator, Translator currentTranslator) {
        boolean z2;
        boolean zAfter;
        boolean z3;
        String subscriptionEnd;
        String email;
        AppCompatImageView image = this.image;
        Intrinsics.m151743i(image, "image");
        ViewExtensionsKt.m108797r(image);
        if (translator == null) {
            this.text.setTextColor(this.colors.m108905j(ViewExtensionsKt.m108792m(this)));
            this.image.setImageResource(com.kursx.smartbook.res.R.drawable.f114227H);
            if (!this.showBorders) {
                TextView text = this.text;
                Intrinsics.m151743i(text, "text");
                ViewExtensionsKt.m108795p(text);
                this.itemView.setBackground(null);
                return;
            }
            TextView text2 = this.text;
            Intrinsics.m151743i(text2, "text");
            ViewExtensionsKt.m108797r(text2);
            this.text.setText(com.kursx.smartbook.shared.R.string.f117720c6);
            this.itemView.setBackgroundResource(R.drawable.f119740l);
            return;
        }
        if (!this.showBorders) {
            TextView text3 = this.text;
            Intrinsics.m151743i(text3, "text");
            ViewExtensionsKt.m108795p(text3);
            AppCompatImageView image2 = this.image;
            Intrinsics.m151743i(image2, "image");
            ViewExtensionsKt.m108773F(image2, Integer.valueOf(TranslatorExtensionsKt.m110172a(translator)));
            this.text.setTextColor(this.colors.m108905j(ViewExtensionsKt.m108792m(this)));
            if (Intrinsics.m151739e(currentTranslator, translator) || ((TranslatorExtensionsKt.m110178g(translator) && TranslatorExtensionsKt.m110178g(currentTranslator)) || ((TranslatorExtensionsKt.m110177f(translator) && TranslatorExtensionsKt.m110177f(currentTranslator)) || (TranslatorExtensionsKt.m110176e(translator) && TranslatorExtensionsKt.m110176e(currentTranslator))))) {
                this.itemView.setBackgroundResource(R.drawable.f119739k);
                return;
            } else {
                this.itemView.setBackground(null);
                return;
            }
        }
        TextView text4 = this.text;
        Intrinsics.m151743i(text4, "text");
        ViewExtensionsKt.m108797r(text4);
        TextView textView = this.text;
        String string = ViewExtensionsKt.m108792m(this).getString(TranslatorExtensionsKt.m110173b(translator));
        Intrinsics.m151743i(string, "getString(...)");
        String strJ = StringsKt.m157963J(string, " ", "\n", false, 4, null);
        if (TranslatorExtensionsKt.m110175d(translator)) {
            PurchasesChecker purchasesChecker = this.purchasesChecker;
            Profile profile = purchasesChecker.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
            UserDto userDto = (UserDto) profile.getUser().getValue();
            if (userDto == null || (subscriptionEnd = userDto.getSubscriptionEnd()) == null) {
                zAfter = false;
            } else {
                try {
                    zAfter = DateTime.f117260a.m108210k(subscriptionEnd).after(new Date());
                } catch (NumberFormatException e3) {
                    UserDto userDto2 = (UserDto) profile.getUser().getValue();
                    if (userDto2 == null || (email = userDto2.getEmail()) == null) {
                        email = "email";
                    }
                    LoggerKt.m108355b(e3, email);
                    zAfter = false;
                }
            }
            if (zAfter) {
                z3 = true;
            } else {
                final Product product = Product.SUBSCRIPTION;
                final EncrDataImpl secretPrefs = purchasesChecker.getSecretPrefs();
                if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.translation.screen.BottomTranslatorHolder$bind$$inlined$isSubscribed$1
                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                        Intrinsics.m151744j(purchasesChecker2, "<this>");
                        return Boolean.valueOf(secretPrefs.getPreferences().m119168p(product.mo108387e(), false));
                    }
                }.invoke(purchasesChecker)).booleanValue()) {
                    z3 = true;
                } else {
                    final Product product2 = Product.HALF_YEAR_SUBSCRIPTION;
                    final EncrDataImpl secretPrefs2 = purchasesChecker.getSecretPrefs();
                    if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.translation.screen.BottomTranslatorHolder$bind$$inlined$isSubscribed$2
                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                            Intrinsics.m151744j(purchasesChecker2, "<this>");
                            return Boolean.valueOf(secretPrefs2.getPreferences().m119168p(product2.mo108387e(), false));
                        }
                    }.invoke(purchasesChecker)).booleanValue()) {
                        z3 = true;
                    } else {
                        final Product product3 = Product.YEAR_SUBSCRIPTION;
                        final EncrDataImpl secretPrefs3 = purchasesChecker.getSecretPrefs();
                        if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.translation.screen.BottomTranslatorHolder$bind$$inlined$isSubscribed$3
                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                                Intrinsics.m151744j(purchasesChecker2, "<this>");
                                return Boolean.valueOf(secretPrefs3.getPreferences().m119168p(product3.mo108387e(), false));
                            }
                        }.invoke(purchasesChecker)).booleanValue()) {
                            z3 = true;
                        } else {
                            final Product product4 = Product.YEAR_SUBSCRIPTION_1;
                            final EncrDataImpl secretPrefs4 = purchasesChecker.getSecretPrefs();
                            if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.translation.screen.BottomTranslatorHolder$bind$$inlined$isSubscribed$4
                                @Override // kotlin.jvm.functions.Function1
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                                    Intrinsics.m151744j(purchasesChecker2, "<this>");
                                    return Boolean.valueOf(secretPrefs4.getPreferences().m119168p(product4.mo108387e(), false));
                                }
                            }.invoke(purchasesChecker)).booleanValue()) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                        }
                    }
                }
            }
            z2 = z3 ? false : true;
        }
        if (z2) {
            strJ = strJ + " (" + StringResKt.m109984b(StringRes.ai, new Object[0]) + ")";
        }
        textView.setText(strJ);
        AppCompatImageView image3 = this.image;
        Intrinsics.m151743i(image3, "image");
        ViewExtensionsKt.m108773F(image3, Integer.valueOf(TranslatorExtensionsKt.m110172a(translator)));
        this.itemView.setBackgroundResource(R.drawable.f119740l);
        if (Intrinsics.m151739e(currentTranslator, translator) || ((TranslatorExtensionsKt.m110178g(translator) && TranslatorExtensionsKt.m110178g(currentTranslator)) || ((TranslatorExtensionsKt.m110177f(translator) && TranslatorExtensionsKt.m110177f(currentTranslator)) || (TranslatorExtensionsKt.m110176e(translator) && TranslatorExtensionsKt.m110176e(currentTranslator))))) {
            this.text.setTextColor(ContextCompat.getColor(ViewExtensionsKt.m108792m(this), com.kursx.smartbook.res.R.color.f114183H));
            this.text.setTypeface(Typeface.DEFAULT_BOLD);
        } else {
            this.text.setTextColor(this.colors.m108905j(ViewExtensionsKt.m108792m(this)));
            this.text.setTypeface(Typeface.DEFAULT);
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m110611g() {
        ProgressBar progress = this.progress;
        Intrinsics.m151743i(progress, "progress");
        ViewExtensionsKt.m108797r(progress);
        AppCompatImageView image = this.image;
        Intrinsics.m151743i(image, "image");
        ViewExtensionsKt.m108795p(image);
    }

    /* JADX INFO: renamed from: h */
    public final void m110612h(boolean hide) {
        if (hide) {
            this.text.setTextColor(-65536);
        } else {
            AppCompatImageView image = this.image;
            Intrinsics.m151743i(image, "image");
            ViewExtensionsKt.m108797r(image);
        }
        ProgressBar progress = this.progress;
        Intrinsics.m151743i(progress, "progress");
        ViewExtensionsKt.m108795p(progress);
    }
}
