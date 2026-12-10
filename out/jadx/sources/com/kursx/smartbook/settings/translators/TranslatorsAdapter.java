package com.kursx.smartbook.settings.translators;

import android.animation.Animator;
import android.animation.ArgbEvaluator;
import android.animation.ObjectAnimator;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.json.C13832nb;
import com.json.C14170v8;
import com.kursx.smartbook.common.RemoteConfig;
import com.kursx.smartbook.drawables.R;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.settings.translators.holder.TranslatorHolder;
import com.kursx.smartbook.settings.translators.p221vm.TranslatorsViewModelEvent;
import com.kursx.smartbook.shared.EncrDataImpl;
import com.kursx.smartbook.shared.LanguageStorage;
import com.kursx.smartbook.shared.PurchasesChecker;
import com.kursx.smartbook.shared.extensions.KotlinExtensionsKt;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import com.kursx.smartbook.shared.holder.SubTitleHolder;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import dagger.hilt.android.scopes.FragmentScoped;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;

/* JADX INFO: loaded from: classes13.dex */
@StabilityInferred
@FragmentScoped
@Metadata(m150670d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u001b\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u001d\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0014H\u0016¢\u0006\u0004\b \u0010!R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010*R\"\u00100\u001a\u00020+8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b\"\u0010.\"\u0004\b&\u0010/R\u0018\u00103\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R(\u0010;\u001a\b\u0012\u0004\u0012\u000205048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b8\u00109\"\u0004\b(\u0010:¨\u0006<"}, m150671d2 = {"Lcom/kursx/smartbook/settings/translators/TranslatorsAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lcom/kursx/smartbook/common/RemoteConfig;", "remoteConfig", "Lcom/kursx/smartbook/prefs/Preferences;", "prefs", "Lcom/kursx/smartbook/shared/PurchasesChecker;", "purchasesChecker", "Lcom/kursx/smartbook/shared/LanguageStorage;", "languageStorage", "Lcom/kursx/smartbook/shared/EncrDataImpl;", "encrData", "<init>", "(Lcom/kursx/smartbook/common/RemoteConfig;Lcom/kursx/smartbook/prefs/Preferences;Lcom/kursx/smartbook/shared/PurchasesChecker;Lcom/kursx/smartbook/shared/LanguageStorage;Lcom/kursx/smartbook/shared/EncrDataImpl;)V", "Lkotlin/ranges/IntRange;", "range", "", C13832nb.f102296q, "(Lkotlin/ranges/IntRange;)V", "", C14170v8.h.f104147L, "getItemViewType", "(I)I", "Landroid/view/ViewGroup;", "parent", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "holder", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "getItemCount", "()I", "j", "Lcom/kursx/smartbook/common/RemoteConfig;", CampaignEx.JSON_KEY_AD_K, "Lcom/kursx/smartbook/prefs/Preferences;", "l", "Lcom/kursx/smartbook/shared/PurchasesChecker;", "m", "Lcom/kursx/smartbook/shared/LanguageStorage;", "Lcom/kursx/smartbook/shared/EncrDataImpl;", "", "o", "Z", "()Z", "(Z)V", "setting", TtmlNode.TAG_P, "Lkotlin/ranges/IntRange;", "animationRange", "", "Lcom/kursx/smartbook/settings/translators/TranslatorItem;", CampaignEx.JSON_KEY_AD_Q, "Ljava/util/List;", "getTranslators", "()Ljava/util/List;", "(Ljava/util/List;)V", "translators", "settings_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class TranslatorsAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final RemoteConfig remoteConfig;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final Preferences prefs;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final PurchasesChecker purchasesChecker;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final LanguageStorage languageStorage;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final EncrDataImpl encrData;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private boolean setting;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private IntRange animationRange;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private List translators;

    public TranslatorsAdapter(RemoteConfig remoteConfig, Preferences prefs, PurchasesChecker purchasesChecker, LanguageStorage languageStorage, EncrDataImpl encrData) {
        Intrinsics.m151744j(remoteConfig, "remoteConfig");
        Intrinsics.m151744j(prefs, "prefs");
        Intrinsics.m151744j(purchasesChecker, "purchasesChecker");
        Intrinsics.m151744j(languageStorage, "languageStorage");
        Intrinsics.m151744j(encrData, "encrData");
        this.remoteConfig = remoteConfig;
        this.prefs = prefs;
        this.purchasesChecker = purchasesChecker;
        this.languageStorage = languageStorage;
        this.encrData = encrData;
        this.translators = new ArrayList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public static final void m107754k(RecyclerView.ViewHolder viewHolder, TranslatorsAdapter translatorsAdapter, View view) {
        Integer numM108801v = ViewExtensionsKt.m108801v(viewHolder);
        if (numM108801v != null) {
            int iIntValue = numM108801v.intValue();
            Object obj = translatorsAdapter.translators.get(iIntValue);
            TranslatorItem.Child child = obj instanceof TranslatorItem.Child ? (TranslatorItem.Child) obj : null;
            if (child != null) {
                child.getOnEvent().invoke(new TranslatorsViewModelEvent.OnCheckItem(iIntValue, true));
                child.getOnEvent().invoke(new TranslatorsViewModelEvent.OnClickItem(iIntValue));
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.translators.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        TranslatorItem translatorItem = (TranslatorItem) this.translators.get(position);
        if (translatorItem instanceof TranslatorItem.Common) {
            return 1;
        }
        if (translatorItem instanceof TranslatorItem.Parent) {
            return 0;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final boolean getSetting() {
        return this.setting;
    }

    /* JADX INFO: renamed from: l */
    public final void m107756l(boolean z2) {
        this.setting = z2;
    }

    /* JADX INFO: renamed from: m */
    public final void m107757m(List list) {
        Intrinsics.m151744j(list, "<set-?>");
        this.translators = list;
    }

    /* JADX INFO: renamed from: n */
    public final void m107758n(IntRange range) {
        Intrinsics.m151744j(range, "range");
        this.animationRange = range;
        notifyItemRangeChanged(range.getFirst(), range.getLast());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        Boolean boolValueOf;
        Intrinsics.m151744j(holder, "holder");
        if (holder instanceof SubTitleHolder) {
            Object obj = this.translators.get(position);
            Intrinsics.m151742h(obj, "null cannot be cast to non-null type com.kursx.smartbook.settings.translators.TranslatorItem.Parent");
            TranslatorItem.Parent parent = (TranslatorItem.Parent) obj;
            String title = parent.getTitle();
            if (title != null) {
                ((SubTitleHolder) holder).m108819g(title);
            } else {
                ((SubTitleHolder) holder).m108818f(parent.getTitleRes());
            }
        } else if (holder instanceof TranslatorHolder) {
            Object obj2 = this.translators.get(position);
            Intrinsics.m151742h(obj2, "null cannot be cast to non-null type com.kursx.smartbook.settings.translators.TranslatorItem.Common");
            ((TranslatorHolder) holder).m107913h((TranslatorItem.Common) obj2, this.setting);
        }
        IntRange intRange = this.animationRange;
        if (intRange != null) {
            boolValueOf = Boolean.valueOf(position <= intRange.getLast() && intRange.getFirst() <= position);
        } else {
            boolValueOf = null;
        }
        if (KotlinExtensionsKt.m108754i(boolValueOf)) {
            ObjectAnimator objectAnimatorOfObject = ObjectAnimator.ofObject(holder.itemView, TtmlNode.ATTR_TTS_BACKGROUND_COLOR, new ArgbEvaluator(), Integer.valueOf(ContextCompat.getColor(ViewExtensionsKt.m108792m(holder), R.color.f109076a)), 0);
            objectAnimatorOfObject.setDuration(3000L);
            objectAnimatorOfObject.addListener(new Animator.AnimatorListener() { // from class: com.kursx.smartbook.settings.translators.TranslatorsAdapter.onBindViewHolder.3
                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationCancel(Animator animation) {
                    Intrinsics.m151744j(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animation) {
                    Intrinsics.m151744j(animation, "animation");
                    TranslatorsAdapter.this.animationRange = null;
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationRepeat(Animator animation) {
                    Intrinsics.m151744j(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animation) {
                    Intrinsics.m151744j(animation, "animation");
                }
            });
            objectAnimatorOfObject.start();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        final RecyclerView.ViewHolder subTitleHolder;
        Intrinsics.m151744j(parent, "parent");
        if (viewType == 0) {
            subTitleHolder = new SubTitleHolder(parent, 8);
        } else {
            if (viewType != 1) {
                throw new IllegalArgumentException(String.valueOf(viewType));
            }
            subTitleHolder = new TranslatorHolder(this.remoteConfig, this.prefs, this.languageStorage, parent, this.purchasesChecker, this.encrData);
        }
        subTitleHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.settings.translators.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TranslatorsAdapter.m107754k(subTitleHolder, this, view);
            }
        });
        return subTitleHolder;
    }
}
