package com.kursx.smartbook.translation.oxford;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.json.C13832nb;
import com.kursx.smartbook.server.oxford.OxfordResponse;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import com.kursx.smartbook.translation.R;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0010\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0013\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\u0011\u0010\r\u001a\u0004\b\u0012\u0010\u000fR\u0017\u0010\u0019\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u001f\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006 "}, m150671d2 = {"Lcom/kursx/smartbook/translation/oxford/PronunciationHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/ViewGroup;", "parent", "<init>", "(Landroid/view/ViewGroup;)V", "Lcom/kursx/smartbook/server/oxford/OxfordResponse$Result$LexicalEntry$Entry$Pronunciation;", "pronunciation", "", "f", "(Lcom/kursx/smartbook/server/oxford/OxfordResponse$Result$LexicalEntry$Entry$Pronunciation;)V", "Landroid/widget/TextView;", "l", "Landroid/widget/TextView;", "getText", "()Landroid/widget/TextView;", "text", "m", "getTranscription", "transcription", "Landroid/widget/ImageView;", C13832nb.f102296q, "Landroid/widget/ImageView;", "g", "()Landroid/widget/ImageView;", "image", "Landroid/widget/ProgressBar;", "o", "Landroid/widget/ProgressBar;", "h", "()Landroid/widget/ProgressBar;", "progressBar", "translation_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class PronunciationHolder extends RecyclerView.ViewHolder {

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final TextView text;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final TextView transcription;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final ImageView image;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private final ProgressBar progressBar;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PronunciationHolder(ViewGroup parent) {
        super(LayoutInflater.from(parent.getContext()).inflate(R.layout.f119856m, parent, false));
        Intrinsics.m151744j(parent, "parent");
        View viewFindViewById = this.itemView.findViewById(R.id.f119741A);
        Intrinsics.m151743i(viewFindViewById, "findViewById(...)");
        this.text = (TextView) viewFindViewById;
        View viewFindViewById2 = this.itemView.findViewById(R.id.f119743B);
        Intrinsics.m151743i(viewFindViewById2, "findViewById(...)");
        this.transcription = (TextView) viewFindViewById2;
        View viewFindViewById3 = this.itemView.findViewById(R.id.f119840z);
        Intrinsics.m151743i(viewFindViewById3, "findViewById(...)");
        this.image = (ImageView) viewFindViewById3;
        View viewFindViewById4 = this.itemView.findViewById(R.id.f119792b);
        Intrinsics.m151743i(viewFindViewById4, "findViewById(...)");
        this.progressBar = (ProgressBar) viewFindViewById4;
    }

    /* JADX INFO: renamed from: f */
    public final void m110533f(OxfordResponse.Result.LexicalEntry.Entry.Pronunciation pronunciation) {
        Intrinsics.m151744j(pronunciation, "pronunciation");
        if (pronunciation.getDialects() != null) {
            TextView textView = this.text;
            ArrayList dialects = pronunciation.getDialects();
            textView.setText(dialects != null ? CollectionsKt.m151091E0(dialects, ", ", null, null, 0, null, null, 62, null) : null);
            this.transcription.setText(pronunciation.getPhoneticSpelling());
        } else {
            this.text.setText(pronunciation.getPhoneticSpelling());
            this.transcription.setText("");
        }
        if (pronunciation.getAudioFile() != null) {
            ViewExtensionsKt.m108797r(this.image);
        } else {
            ViewExtensionsKt.m108795p(this.image);
        }
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final ImageView getImage() {
        return this.image;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final ProgressBar getProgressBar() {
        return this.progressBar;
    }
}
