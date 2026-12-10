package com.kursx.smartbook.translation.holder;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.json.C13832nb;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import com.kursx.smartbook.shared.preferences.TextPreferences;
import com.kursx.smartbook.shared.preferences.TextPreferencesKt;
import com.kursx.smartbook.translation.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\n\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0016\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0011\u001a\u0004\b\u0015\u0010\u0013R\u0017\u0010\u001c\u001a\u00020\u00178\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, m150671d2 = {"Lcom/kursx/smartbook/translation/holder/WordHeaderHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/ViewGroup;", "parent", "Lcom/kursx/smartbook/shared/preferences/TextPreferences;", "sourceTextPreferences", "translationTextPreferences", "<init>", "(Landroid/view/ViewGroup;Lcom/kursx/smartbook/shared/preferences/TextPreferences;Lcom/kursx/smartbook/shared/preferences/TextPreferences;)V", "", "word", "partOfSpeech", "", "f", "(Ljava/lang/String;Ljava/lang/String;)V", "Landroid/widget/TextView;", "l", "Landroid/widget/TextView;", "getWord", "()Landroid/widget/TextView;", "m", "getPos", "pos", "Landroid/widget/ImageView;", C13832nb.f102296q, "Landroid/widget/ImageView;", "getAdd", "()Landroid/widget/ImageView;", "add", "translation_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class WordHeaderHolder extends RecyclerView.ViewHolder {

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final TextView word;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final TextView pos;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final ImageView add;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WordHeaderHolder(ViewGroup parent, TextPreferences textPreferences, TextPreferences textPreferences2) {
        super(LayoutInflater.from(parent.getContext()).inflate(R.layout.f119860q, parent, false));
        Intrinsics.m151744j(parent, "parent");
        View viewFindViewById = this.itemView.findViewById(R.id.f119748D0);
        Intrinsics.m151743i(viewFindViewById, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById;
        this.word = textView;
        View viewFindViewById2 = this.itemView.findViewById(R.id.f119786W0);
        Intrinsics.m151743i(viewFindViewById2, "findViewById(...)");
        TextView textView2 = (TextView) viewFindViewById2;
        this.pos = textView2;
        View viewFindViewById3 = this.itemView.findViewById(R.id.f119746C0);
        Intrinsics.m151743i(viewFindViewById3, "findViewById(...)");
        ImageView imageView = (ImageView) viewFindViewById3;
        this.add = imageView;
        TextPreferencesKt.m108915a(textView, textPreferences);
        TextPreferencesKt.m108915a(textView2, textPreferences2);
        ViewExtensionsKt.m108795p(imageView);
    }

    /* JADX INFO: renamed from: f */
    public final void m110525f(String word, String partOfSpeech) {
        Intrinsics.m151744j(word, "word");
        Intrinsics.m151744j(partOfSpeech, "partOfSpeech");
        this.word.setText(word);
        this.pos.setText(partOfSpeech);
    }
}
