package com.kursx.smartbook.translation.holder;

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.core.app.NotificationCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.json.C13832nb;
import com.json.mediationsdk.IronSourceSegment;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import com.kursx.smartbook.shared.preferences.Colors;
import com.kursx.smartbook.shared.preferences.TextPreferences;
import com.kursx.smartbook.shared.preferences.TextPreferencesKt;
import com.kursx.smartbook.translation.GenController;
import com.kursx.smartbook.translation.R;
import com.kursx.smartbook.translation.WordCardManagerButtonController;
import com.kursx.smartbook.translation.adapter.TranslationHeaderItem;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0017\u0010\u001f\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\"\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\b \u0010\u001c\u001a\u0004\b!\u0010\u001eR\u0017\u0010%\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\b#\u0010\u001c\u001a\u0004\b$\u0010\u001eR\u0017\u0010(\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\b&\u0010\u001c\u001a\u0004\b'\u0010\u001eR\u0017\u0010.\u001a\u00020)8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u0017\u00104\u001a\u00020/8\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R\u0017\u0010:\u001a\u0002058\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R;\u0010B\u001a&\u0012\f\u0012\n =*\u0004\u0018\u00010<0< =*\u0012\u0012\u000e\b\u0001\u0012\n =*\u0004\u0018\u00010<0<0;0;8\u0006¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A¨\u0006C"}, m150671d2 = {"Lcom/kursx/smartbook/translation/holder/TranslationHeaderHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/ViewGroup;", "parent", "Lcom/kursx/smartbook/shared/preferences/TextPreferences;", "sourceTextPreferences", "translationTextPreferences", "Lcom/kursx/smartbook/shared/preferences/Colors;", "colors", "Lcom/kursx/smartbook/translation/WordCardManagerButtonController;", "wordCardManagerButtonController", "<init>", "(Landroid/view/ViewGroup;Lcom/kursx/smartbook/shared/preferences/TextPreferences;Lcom/kursx/smartbook/shared/preferences/TextPreferences;Lcom/kursx/smartbook/shared/preferences/Colors;Lcom/kursx/smartbook/translation/WordCardManagerButtonController;)V", "Lcom/kursx/smartbook/translation/adapter/TranslationHeaderItem;", "item", "Lkotlinx/coroutines/CoroutineScope;", "coroutineScope", "", "i", "(Lcom/kursx/smartbook/translation/adapter/TranslationHeaderItem;Lkotlinx/coroutines/CoroutineScope;)V", "l", "Lcom/kursx/smartbook/translation/WordCardManagerButtonController;", "Lkotlinx/coroutines/Job;", "m", "Lkotlinx/coroutines/Job;", "addButtonJob", "Landroid/widget/TextView;", C13832nb.f102296q, "Landroid/widget/TextView;", "getWord", "()Landroid/widget/TextView;", "word", "o", "getPos", "pos", TtmlNode.TAG_P, "getGen", IronSourceSegment.GENDER, CampaignEx.JSON_KEY_AD_Q, "getFl", "fl", "Landroid/widget/ImageView;", "r", "Landroid/widget/ImageView;", "j", "()Landroid/widget/ImageView;", "add", "Landroid/widget/ProgressBar;", "s", "Landroid/widget/ProgressBar;", CampaignEx.JSON_KEY_AD_K, "()Landroid/widget/ProgressBar;", NotificationCompat.CATEGORY_PROGRESS, "", "t", "I", "getToTextColor", "()I", "toTextColor", "", "", "kotlin.jvm.PlatformType", "u", "[Ljava/lang/String;", "getGenders", "()[Ljava/lang/String;", "genders", "translation_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class TranslationHeaderHolder extends RecyclerView.ViewHolder {

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final WordCardManagerButtonController wordCardManagerButtonController;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private Job addButtonJob;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final TextView word;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private final TextView pos;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private final TextView gen;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private final TextView fl;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private final ImageView add;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private final ProgressBar progress;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private final int toTextColor;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    private final String[] genders;

    /* JADX INFO: loaded from: classes10.dex */
    @Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f120542a;

        static {
            int[] iArr = new int[GenController.Gender.values().length];
            try {
                iArr[GenController.Gender.M.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[GenController.Gender.F.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[GenController.Gender.N.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f120542a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TranslationHeaderHolder(ViewGroup parent, TextPreferences textPreferences, TextPreferences textPreferences2, Colors colors, WordCardManagerButtonController wordCardManagerButtonController) {
        super(LayoutInflater.from(parent.getContext()).inflate(R.layout.f119860q, parent, false));
        Intrinsics.m151744j(parent, "parent");
        Intrinsics.m151744j(colors, "colors");
        Intrinsics.m151744j(wordCardManagerButtonController, "wordCardManagerButtonController");
        this.wordCardManagerButtonController = wordCardManagerButtonController;
        View viewFindViewById = this.itemView.findViewById(R.id.f119748D0);
        Intrinsics.m151743i(viewFindViewById, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById;
        this.word = textView;
        View viewFindViewById2 = this.itemView.findViewById(R.id.f119786W0);
        Intrinsics.m151743i(viewFindViewById2, "findViewById(...)");
        TextView textView2 = (TextView) viewFindViewById2;
        this.pos = textView2;
        View viewFindViewById3 = this.itemView.findViewById(R.id.f119784V0);
        Intrinsics.m151743i(viewFindViewById3, "findViewById(...)");
        this.gen = (TextView) viewFindViewById3;
        View viewFindViewById4 = this.itemView.findViewById(R.id.f119782U0);
        Intrinsics.m151743i(viewFindViewById4, "findViewById(...)");
        TextView textView3 = (TextView) viewFindViewById4;
        this.fl = textView3;
        View viewFindViewById5 = this.itemView.findViewById(R.id.f119746C0);
        Intrinsics.m151743i(viewFindViewById5, "findViewById(...)");
        ImageView imageView = (ImageView) viewFindViewById5;
        this.add = imageView;
        View viewFindViewById6 = this.itemView.findViewById(R.id.f119755H);
        Intrinsics.m151743i(viewFindViewById6, "findViewById(...)");
        this.progress = (ProgressBar) viewFindViewById6;
        Context context = parent.getContext();
        Intrinsics.m151743i(context, "getContext(...)");
        this.toTextColor = colors.m108905j(context);
        String[] stringArray = parent.getContext().getResources().getStringArray(com.kursx.smartbook.shared.R.array.f117412a);
        Intrinsics.m151743i(stringArray, "getStringArray(...)");
        this.genders = stringArray;
        TextPreferencesKt.m108915a(textView, textPreferences);
        TextPreferencesKt.m108915a(textView2, textPreferences2);
        TextPreferencesKt.m108915a(textView3, textPreferences2);
        if (textPreferences != null) {
            imageView.setColorFilter(colors.m108899c(ViewExtensionsKt.m108792m(this)), PorterDuff.Mode.SRC_IN);
        }
        this.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.translation.holder.l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TranslationHeaderHolder.m110520g(this.f120578b, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static final void m110520g(TranslationHeaderHolder translationHeaderHolder, View view) {
        translationHeaderHolder.add.performClick();
    }

    /* JADX INFO: renamed from: i */
    public final void m110522i(TranslationHeaderItem item, CoroutineScope coroutineScope) {
        int i3;
        Intrinsics.m151744j(item, "item");
        Intrinsics.m151744j(coroutineScope, "coroutineScope");
        this.word.setText(item.getText());
        this.pos.setText(item.getPos());
        TextView textView = this.fl;
        String fl = item.getFl();
        if (fl == null) {
            fl = "";
        }
        textView.setText(fl);
        if (item.getGen() != null) {
            GenController.Gender genderM110043a = GenController.Gender.INSTANCE.m110043a(item.getGen());
            if (genderM110043a != GenController.Gender.NON) {
                this.gen.setText(this.genders[genderM110043a.getIndex()]);
            } else {
                this.gen.setText(item.getGen());
            }
            int i4 = WhenMappings.f120542a[genderM110043a.ordinal()];
            if (i4 == 1) {
                i3 = -16776961;
            } else if (i4 != 2) {
                i3 = i4 != 3 ? this.toTextColor : -16711936;
            } else {
                i3 = -65536;
            }
            this.gen.setTextColor(i3);
        } else {
            this.gen.setText("");
        }
        Job job = this.addButtonJob;
        if (job != null) {
            Job.DefaultImpls.m158513a(job, null, 1, null);
        }
        this.addButtonJob = BuildersKt__Builders_commonKt.m158294d(coroutineScope, null, null, new TranslationHeaderHolder$bind$1(this, item, null), 3, null);
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final ImageView getAdd() {
        return this.add;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final ProgressBar getProgress() {
        return this.progress;
    }
}
