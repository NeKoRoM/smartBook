package com.kursx.smartbook.translation.oxford;

import android.media.MediaPlayer;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.json.C14170v8;
import com.kursx.smartbook.server.oxford.OxfordResponse;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import com.kursx.smartbook.translation.oxford.PronunciationAdapter;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.io.IOException;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001f\u0012\u0016\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0014\u0010\u0015R'\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u00058\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018¨\u0006\u0019"}, m150671d2 = {"Lcom/kursx/smartbook/translation/oxford/PronunciationAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/kursx/smartbook/translation/oxford/PronunciationHolder;", "Ljava/util/ArrayList;", "Lcom/kursx/smartbook/server/oxford/OxfordResponse$Result$LexicalEntry$Entry$Pronunciation;", "Lkotlin/collections/ArrayList;", "pronunciations", "<init>", "(Ljava/util/ArrayList;)V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "l", "(Landroid/view/ViewGroup;I)Lcom/kursx/smartbook/translation/oxford/PronunciationHolder;", "holder", C14170v8.h.f104147L, "", CampaignEx.JSON_KEY_AD_K, "(Lcom/kursx/smartbook/translation/oxford/PronunciationHolder;I)V", "getItemCount", "()I", "j", "Ljava/util/ArrayList;", "()Ljava/util/ArrayList;", "translation_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class PronunciationAdapter extends RecyclerView.Adapter<PronunciationHolder> {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final ArrayList pronunciations;

    public PronunciationAdapter(ArrayList pronunciations) {
        Intrinsics.m151744j(pronunciations, "pronunciations");
        this.pronunciations = pronunciations;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public static final void m110528m(final PronunciationHolder pronunciationHolder, PronunciationAdapter pronunciationAdapter, View view) throws IOException {
        Integer numM108801v = ViewExtensionsKt.m108801v(pronunciationHolder);
        if (numM108801v != null) {
            int iIntValue = numM108801v.intValue();
            ViewExtensionsKt.m108795p(pronunciationHolder.getImage());
            if (((OxfordResponse.Result.LexicalEntry.Entry.Pronunciation) pronunciationAdapter.pronunciations.get(iIntValue)).getAudioFile() == null) {
                return;
            }
            ViewExtensionsKt.m108795p(pronunciationHolder.getImage());
            ViewExtensionsKt.m108797r(pronunciationHolder.getProgressBar());
            MediaPlayer mediaPlayer = new MediaPlayer();
            mediaPlayer.setDataSource(((OxfordResponse.Result.LexicalEntry.Entry.Pronunciation) pronunciationAdapter.pronunciations.get(iIntValue)).getAudioFile());
            mediaPlayer.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: g1.b
                @Override // android.media.MediaPlayer.OnCompletionListener
                public final void onCompletion(MediaPlayer mediaPlayer2) {
                    PronunciationAdapter.m110529n(pronunciationHolder, mediaPlayer2);
                }
            });
            try {
                mediaPlayer.prepare();
                mediaPlayer.start();
            } catch (IOException e3) {
                e3.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public static final void m110529n(PronunciationHolder pronunciationHolder, MediaPlayer mediaPlayer) {
        ViewExtensionsKt.m108797r(pronunciationHolder.getImage());
        ViewExtensionsKt.m108795p(pronunciationHolder.getProgressBar());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.pronunciations.size();
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final ArrayList getPronunciations() {
        return this.pronunciations;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(PronunciationHolder holder, int position) {
        Intrinsics.m151744j(holder, "holder");
        Object obj = this.pronunciations.get(position);
        Intrinsics.m151743i(obj, "get(...)");
        holder.m110533f((OxfordResponse.Result.LexicalEntry.Entry.Pronunciation) obj);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public PronunciationHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.m151744j(parent, "parent");
        final PronunciationHolder pronunciationHolder = new PronunciationHolder(parent);
        pronunciationHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: g1.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws IOException {
                PronunciationAdapter.m110528m(pronunciationHolder, this, view);
            }
        });
        return pronunciationHolder;
    }
}
