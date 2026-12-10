package com.kursx.smartbook.settings.reader;

import android.content.Context;
import androidx.compose.runtime.internal.StabilityInferred;
import com.json.C14170v8;
import com.kursx.smartbook.p211db.book.ChapterModel;
import com.kursx.smartbook.reader.binder.TxtBinder;
import com.kursx.smartbook.reader.item.ParagraphItem;
import com.kursx.smartbook.reader.provider.source.ChapterTextProvider;
import com.kursx.smartbook.shared.R;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00020\rH\u0014¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0018\u001a\u00020\u00138\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, m150671d2 = {"Lcom/kursx/smartbook/settings/reader/ChapterTextProviderStub;", "Lcom/kursx/smartbook/reader/provider/source/ChapterTextProvider;", "Lcom/kursx/smartbook/reader/item/ParagraphItem;", "Lcom/kursx/smartbook/db/book/ChapterModel;", "chapterModel", "Landroid/content/Context;", "context", "<init>", "(Lcom/kursx/smartbook/db/book/ChapterModel;Landroid/content/Context;)V", "", C14170v8.h.f104147L, "i", "(I)Lcom/kursx/smartbook/reader/item/ParagraphItem;", "", "e", "()Ljava/util/List;", "c", "Ljava/util/List;", "paragraphs", "Lcom/kursx/smartbook/reader/binder/TxtBinder;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/kursx/smartbook/reader/binder/TxtBinder;", "h", "()Lcom/kursx/smartbook/reader/binder/TxtBinder;", "binder", "settings_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class ChapterTextProviderStub extends ChapterTextProvider<ParagraphItem> {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final List paragraphs;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final TxtBinder binder;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChapterTextProviderStub(ChapterModel chapterModel, Context context) {
        super(chapterModel.getBookEntity(), chapterModel.getBookmark().m101751d());
        Intrinsics.m151744j(chapterModel, "chapterModel");
        Intrinsics.m151744j(context, "context");
        this.paragraphs = CollectionsKt.m151045q(new ParagraphItem("He was an old man who fished alone in a skiff in the Gulf Stream and he had gone eighty-four days now without taking a fish.", "Старик рыбачил один на своей лодке в Гольфстриме. Вот уже восемьдесят четыре дня он ходил в море и не поймал ни одной рыбы."), new ParagraphItem("In the first forty days a boy had been with him", context.getString(R.string.f117731d7)), new ParagraphItem("But after forty days without a fish the boy's parents had told him that the old man was now definitely and finally salao, which is the worst form of unlucky, and the boy had gone at their orders in another boat which caught three good fish the first week.", "Но день за днем не приносил улова, и родители сказали мальчику, что старик теперь уже явно salao, то есть «самый что ни на есть невезучий», и велели ходить в море на другой лодке, которая действительно привезла три хорошие рыбы в первую же неделю."), new ParagraphItem("It made the boy sad to see the old man come in each day with his skiff empty and he always went down to help him carry either the coiled lines or the gaff and harpoon and the sail that was furled around the mast.", "Мальчику тяжело было смотреть, как старик каждый день возвращается ни с чем, и он выходил на берег, чтобы помочь ему отнести домой снасти или багор, гарпун и обернутый вокруг мачты парус."), new ParagraphItem("The sail was patched with flour sacks and, furled, it looked like the flag of permanent defeat.", "Парус был весь в заплатах из мешковины и, свернутый, напоминал знамя наголову разбитого полка."), new ParagraphItem("The old man was thin and gaunt with deep wrinkles in the back of his neck. The brown blotches of the benevolent skin cancer the sun brings from its reflection on the tropic sea were on his cheeks.", "Старик был худ и изможден, затылок его прорезали глубокие морщины, а щеки были покрыты коричневыми пятнами неопасного кожного рака, который вызывают солнечные лучи, отраженные гладью тропического моря."), new ParagraphItem("The blotches ran well down the sides of his face and his hands had the deep-creased scars from handling heavy fish on the cords.", "Пятна спускались по щекам до самой шеи, на руках виднелись глубокие шрамы, прорезанные бечевой, когда он вытаскивал крупную рыбу."), new ParagraphItem("But none of these scars were fresh.", "Однако свежих шрамов не было."), new ParagraphItem("They were as old as erosions in a fishless desert.", "Они были стары, как трещины в давно уже безводной пустыне."));
        this.binder = new TxtBinder(false, 1, null);
    }

    @Override // com.kursx.smartbook.reader.provider.source.ChapterTextProvider
    /* JADX INFO: renamed from: e, reason: from getter */
    protected List getParagraphs() {
        return this.paragraphs;
    }

    @Override // com.kursx.smartbook.reader.provider.source.ChapterTextProvider
    /* JADX INFO: renamed from: h, reason: from getter and merged with bridge method [inline-methods] */
    public TxtBinder mo105810a() {
        return this.binder;
    }

    @Override // com.kursx.smartbook.reader.provider.source.ChapterTextProvider
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public ParagraphItem mo105813d(int position) {
        return (ParagraphItem) this.paragraphs.get(position);
    }
}
