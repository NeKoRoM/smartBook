package com.p346my.target;

import android.content.Context;
import android.text.TextUtils;
import com.p346my.target.common.models.ImageData;
import com.p346my.target.common.models.VideoData;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.my.target.d1 */
/* JADX INFO: loaded from: classes3.dex */
public class C17753d1 extends AbstractC17717b1 {
    public C17753d1(C18018s c18018s, C17853j c17853j, Context context) {
        super(c18018s, c17853j, 2, context);
    }

    /* JADX INFO: renamed from: a */
    public static C17753d1 m116646a(C18018s c18018s, C17853j c17853j, Context context) {
        return new C17753d1(c18018s, c17853j, context);
    }

    /* JADX INFO: renamed from: a */
    public boolean m116647a(JSONObject jSONObject, C17757d5 c17757d5) {
        VideoData videoDataChooseBest;
        VideoData videoDataM116648b;
        if (m116483d(jSONObject, c17757d5)) {
            return true;
        }
        float duration = c17757d5.getDuration();
        if (duration <= 0.0f) {
            m116479a("Bad value", "wrong videoBanner duration " + duration, c17757d5.getId());
            return false;
        }
        c17757d5.setCloseActionText(jSONObject.optString("closeActionText", "Close"));
        c17757d5.setReplayActionText(jSONObject.optString("replayActionText", c17757d5.getReplayActionText()));
        c17757d5.setCloseDelayActionText(jSONObject.optString("closeDelayActionText", c17757d5.getCloseDelayActionText()));
        Boolean boolM117848k = this.f127872a.m117848k();
        c17757d5.setAutoMute(boolM117848k != null ? boolM117848k.booleanValue() : jSONObject.optBoolean("automute", c17757d5.isAutoMute()));
        c17757d5.setShowPlayerControls(jSONObject.optBoolean("showPlayerControls", c17757d5.isShowPlayerControls()));
        Boolean boolM117850l = this.f127872a.m117850l();
        c17757d5.setAutoPlay(boolM117850l != null ? boolM117850l.booleanValue() : jSONObject.optBoolean("autoplay", c17757d5.isAutoPlay()));
        c17757d5.setHasCtaButton(jSONObject.optBoolean("hasCtaButton", c17757d5.isHasCtaButton()));
        m116480a(jSONObject, (AbstractC17786f0) c17757d5);
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("shoppable");
        if (jSONObjectOptJSONObject != null) {
            c17757d5.setShoppableBanner(m116484e(jSONObjectOptJSONObject, c17757d5));
        }
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("shoppableAdsData");
        if (jSONObjectOptJSONObject2 != null) {
            c17757d5.setShoppableAdsData(C17846i9.m117014a(this.f127872a, this.f127873b, this.f127874c).m117015a(jSONObjectOptJSONObject2, c17757d5.getId()));
        }
        m116482c(jSONObject, c17757d5);
        String strOptString = jSONObject.optString("previewLink");
        if (!TextUtils.isEmpty(strOptString)) {
            c17757d5.setPreview(ImageData.newImageData(strOptString, jSONObject.optInt("previewWidth"), jSONObject.optInt("previewHeight")));
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("mediafiles");
        if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() == 0) {
            AbstractC17864ja.m117087a("CommonVideoParser: Mediafiles array is empty");
            m116479a("Required field", "unable to find mediaFiles in MediaBanner", c17757d5.getId());
            return false;
        }
        ArrayList arrayList = new ArrayList();
        int length = jSONArrayOptJSONArray.length();
        for (int i3 = 0; i3 < length; i3++) {
            JSONObject jSONObjectOptJSONObject3 = jSONArrayOptJSONArray.optJSONObject(i3);
            if (jSONObjectOptJSONObject3 != null && (videoDataM116648b = m116648b(jSONObjectOptJSONObject3, c17757d5.getId())) != null) {
                arrayList.add(videoDataM116648b);
            }
        }
        if (arrayList.size() <= 0 || (videoDataChooseBest = VideoData.chooseBest(arrayList, this.f127873b.getVideoQuality())) == null) {
            return false;
        }
        c17757d5.setMediaData(videoDataChooseBest);
        return true;
    }

    /* JADX INFO: renamed from: b */
    public final VideoData m116648b(JSONObject jSONObject, String str) {
        String strOptString = jSONObject.optString("src");
        int iOptInt = jSONObject.optInt("width");
        int iOptInt2 = jSONObject.optInt("height");
        if (!TextUtils.isEmpty(strOptString) && iOptInt > 0 && iOptInt2 > 0) {
            VideoData videoDataNewVideoData = VideoData.newVideoData(strOptString, iOptInt, iOptInt2);
            videoDataNewVideoData.setBitrate(jSONObject.optInt("bitrate"));
            if (!videoDataNewVideoData.getUrl().endsWith(VideoData.M3U8) || AbstractC17825h5.m116924b()) {
                return videoDataNewVideoData;
            }
            AbstractC17864ja.m117087a("CommonVideoParser: HLS Video does not supported, add 'androidx.media3:media3-exoplayer-hls' dependency to play HLS video ");
            return null;
        }
        m116479a("Bad value", "bad mediafile object, src = " + strOptString + ", width = " + iOptInt + ", height = " + iOptInt2, str);
        return null;
    }
}
