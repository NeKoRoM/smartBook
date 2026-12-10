package com.kursx.smartbook.store.holder;

import android.support.v4.media.session.PlaybackStateCompat;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.kursx.smartbook.entities.TextTranslator;
import com.kursx.smartbook.entities.Translator;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.server.ExtensionsKt;
import com.kursx.smartbook.shared.DisplayManager;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import com.kursx.smartbook.store.R;
import com.kursx.smartbook.store.StoreItem;
import com.kursx.smartbook.store.databinding.ItemTextTranslatorsBinding;
import com.kursx.smartbook.translation.TranslatorExtensionsKt;
import java.io.File;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0010\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m150671d2 = {"Lcom/kursx/smartbook/store/holder/TextTranslatorsHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/ViewGroup;", "parent", "Lcom/kursx/smartbook/prefs/Preferences;", "prefs", "<init>", "(Landroid/view/ViewGroup;Lcom/kursx/smartbook/prefs/Preferences;)V", "Lcom/kursx/smartbook/store/StoreItem$TextTranslators;", "item", "", "f", "(Lcom/kursx/smartbook/store/StoreItem$TextTranslators;)V", "Lcom/kursx/smartbook/store/databinding/ItemTextTranslatorsBinding;", "l", "Lcom/kursx/smartbook/store/databinding/ItemTextTranslatorsBinding;", "binding", "store_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class TextTranslatorsHolder extends RecyclerView.ViewHolder {

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final ItemTextTranslatorsBinding binding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextTranslatorsHolder(ViewGroup parent, Preferences prefs) {
        super(LayoutInflater.from(parent.getContext()).inflate(R.layout.f119073h, parent, false));
        Intrinsics.m151744j(parent, "parent");
        Intrinsics.m151744j(prefs, "prefs");
        ItemTextTranslatorsBinding itemTextTranslatorsBindingM109560a = ItemTextTranslatorsBinding.m109560a(this.itemView);
        Intrinsics.m151743i(itemTextTranslatorsBindingM109560a, "bind(...)");
        this.binding = itemTextTranslatorsBindingM109560a;
        List listM102634h = Translator.INSTANCE.m102634h();
        for (TextTranslator textTranslator : CollectionsKt.m151103Q0(CollectionsKt.m151103Q0(Intrinsics.m151739e(prefs.m104959v(), "uk") ? CollectionsKt.m151103Q0(listM102634h, TextTranslator.YandexText) : listM102634h, TextTranslator.Text), TextTranslator.Offline)) {
            if (ExtensionsKt.m106055b(textTranslator).getToLanguages().contains(prefs.m104959v())) {
                LinearLayout linearLayout = this.binding.f119385f;
                AppCompatImageView appCompatImageView = new AppCompatImageView(parent.getContext());
                ViewExtensionsKt.m108773F(appCompatImageView, Integer.valueOf(TranslatorExtensionsKt.m110172a(textTranslator)));
                DisplayManager displayManager = DisplayManager.f117298a;
                int iM108240b = displayManager.m108240b(20);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(iM108240b, iM108240b);
                int iM108240b2 = displayManager.m108240b(6);
                layoutParams.setMargins(iM108240b2, iM108240b2, iM108240b2, iM108240b2);
                appCompatImageView.setLayoutParams(layoutParams);
                linearLayout.addView(appCompatImageView);
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m109580f(StoreItem.TextTranslators item) {
        File video;
        Intrinsics.m151744j(item, "item");
        this.itemView.setClickable(item.getVideoLink() != null || ((video = item.getVideo()) != null && video.exists() && video.length() > PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM));
    }
}
