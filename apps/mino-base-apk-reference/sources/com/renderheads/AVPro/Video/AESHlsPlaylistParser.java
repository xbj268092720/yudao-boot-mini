package com.renderheads.AVPro.Video;

import android.net.Uri;
import androidx.media3.exoplayer.hls.playlist.HlsMediaPlaylist;
import androidx.media3.exoplayer.hls.playlist.HlsPlaylist;
import androidx.media3.exoplayer.hls.playlist.HlsPlaylistParser;
import androidx.media3.exoplayer.upstream.ParsingLoadable;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public final class AESHlsPlaylistParser implements ParsingLoadable.Parser<HlsPlaylist> {
    private final HlsPlaylistParser m_HlsPlaylistParser = new HlsPlaylistParser();
    private final String m_Key;

    public final class SegmentFactory {
        public final ArrayList aOldSegments = new ArrayList();
        public final ArrayList aNewSegments = new ArrayList();

        public final HlsMediaPlaylist.Segment GetSegment(HlsMediaPlaylist.Segment segment, String str) {
            HlsMediaPlaylist.Segment segment2;
            if (segment != null) {
                for (int i = 0; i < this.aOldSegments.size(); i++) {
                    HlsMediaPlaylist.Segment segment3 = (HlsMediaPlaylist.Segment) this.aOldSegments.get(i);
                    if (segment3 != null && segment3 == segment) {
                        segment2 = (HlsMediaPlaylist.Segment) this.aNewSegments.get(i);
                        break;
                    }
                }
                segment2 = null;
            } else {
                segment2 = null;
            }
            if (segment2 != null) {
                return segment2;
            }
            HlsMediaPlaylist.Segment segment4 = new HlsMediaPlaylist.Segment(segment.url, segment.byteRangeOffset, segment.byteRangeLength, str, segment.encryptionIV);
            this.aOldSegments.add(segment);
            this.aNewSegments.add(segment4);
            return segment4;
        }
    }

    public AESHlsPlaylistParser(String str) {
        this.m_Key = str;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // androidx.media3.exoplayer.upstream.ParsingLoadable.Parser
    public HlsPlaylist parse(Uri uri, InputStream inputStream) {
        SegmentFactory segmentFactory;
        List list;
        int i;
        int i2;
        HlsMediaPlaylist hlsMediaPlaylist;
        int i3;
        SegmentFactory segmentFactory2;
        int i4;
        List list2;
        HlsMediaPlaylist hlsMediaPlaylist2;
        int i5;
        SegmentFactory segmentFactory3;
        int i6;
        List list3;
        HlsMediaPlaylist.Segment segment;
        int i7;
        int i8;
        List list4;
        Object[] objArr = new Object[2];
        int i9 = 0;
        objArr[0] = uri.getPath();
        String str = this.m_Key;
        if (str == null) {
            str = "";
        }
        objArr[1] = str;
        AVPLog.Debug("AesHlsPlaylistParser.parse - uri: {0}, key: {1}", objArr);
        HlsPlaylistParser hlsPlaylistParser = this.m_HlsPlaylistParser;
        HlsPlaylist hlsPlaylist = hlsPlaylistParser != null ? hlsPlaylistParser.parse(uri, inputStream) : null;
        boolean z = hlsPlaylist instanceof HlsMediaPlaylist;
        String str2 = this.m_Key;
        if ((!z || !(str2 != null)) || str2.isEmpty()) {
            return hlsPlaylist;
        }
        String str3 = "data:application/octet-stream;base64," + this.m_Key;
        AVPLog.Debug("AesHlsPlaylistParser.parse - newURI: {0}", str3);
        HlsMediaPlaylist hlsMediaPlaylist3 = (HlsMediaPlaylist) hlsPlaylist;
        List<HlsMediaPlaylist.Segment> list5 = hlsMediaPlaylist3.segments;
        int size = list5 != null ? list5.size() : 0;
        List arrayList = size > 0 ? new ArrayList() : hlsMediaPlaylist3.segments;
        SegmentFactory segmentFactory4 = new SegmentFactory();
        int i10 = 0;
        while (i10 < size) {
            HlsMediaPlaylist.Segment segment2 = hlsMediaPlaylist3.segments.get(i10);
            if (segment2 != null) {
                HlsMediaPlaylist.Segment segment3 = segment2.initializationSegment;
                HlsMediaPlaylist.Segment segmentGetSegment = segment3 != null ? segmentFactory4.GetSegment(segment3, str3) : null;
                List<HlsMediaPlaylist.Part> list6 = segment2.parts;
                int size2 = list6 != null ? list6.size() : i9;
                List arrayList2 = size2 > 0 ? new ArrayList() : segment2.parts;
                int i11 = i9;
                while (i11 < size2) {
                    HlsMediaPlaylist.Part part = segment2.parts.get(i11);
                    if (part != null) {
                        HlsMediaPlaylist.Segment segment4 = part.initializationSegment;
                        i5 = size;
                        list3 = arrayList2;
                        i7 = size2;
                        i8 = i10;
                        hlsMediaPlaylist2 = hlsMediaPlaylist3;
                        i6 = i11;
                        segmentFactory3 = segmentFactory4;
                        segment = segment2;
                        list4 = arrayList;
                        list3.add(new HlsMediaPlaylist.Part(part.url, segment4 != null ? segmentFactory4.GetSegment(segment4, str3) : null, part.durationUs, part.relativeDiscontinuitySequence, part.relativeStartTimeUs, part.drmInitData, str3, part.encryptionIV, part.byteRangeOffset, part.byteRangeLength, part.hasGapTag, part.isIndependent, part.isPreload));
                    } else {
                        hlsMediaPlaylist2 = hlsMediaPlaylist3;
                        i5 = size;
                        segmentFactory3 = segmentFactory4;
                        i6 = i11;
                        list3 = arrayList2;
                        segment = segment2;
                        i7 = size2;
                        i8 = i10;
                        list4 = arrayList;
                    }
                    i11 = i6 + 1;
                    segmentFactory4 = segmentFactory3;
                    segment2 = segment;
                    arrayList = list4;
                    arrayList2 = list3;
                    size2 = i7;
                    i10 = i8;
                    hlsMediaPlaylist3 = hlsMediaPlaylist2;
                    size = i5;
                }
                hlsMediaPlaylist = hlsMediaPlaylist3;
                i3 = size;
                segmentFactory2 = segmentFactory4;
                HlsMediaPlaylist.Segment segment5 = segment2;
                i4 = i10;
                HlsMediaPlaylist.Segment segment6 = new HlsMediaPlaylist.Segment(segment5.url, segmentGetSegment, segment5.title, segment5.durationUs, segment5.relativeDiscontinuitySequence, segment5.relativeStartTimeUs, segment5.drmInitData, str3, segment5.encryptionIV, segment5.byteRangeOffset, segment5.byteRangeLength, segment5.hasGapTag, arrayList2);
                list2 = arrayList;
                list2.add(segment6);
            } else {
                hlsMediaPlaylist = hlsMediaPlaylist3;
                i3 = size;
                segmentFactory2 = segmentFactory4;
                i4 = i10;
                list2 = arrayList;
            }
            i10 = i4 + 1;
            size = i3;
            segmentFactory4 = segmentFactory2;
            arrayList = list2;
            hlsMediaPlaylist3 = hlsMediaPlaylist;
            i9 = 0;
        }
        HlsMediaPlaylist hlsMediaPlaylist4 = hlsMediaPlaylist3;
        SegmentFactory segmentFactory5 = segmentFactory4;
        List list7 = arrayList;
        List<HlsMediaPlaylist.Part> list8 = hlsMediaPlaylist4.trailingParts;
        int size3 = list8 != null ? list8.size() : 0;
        List arrayList3 = size3 > 0 ? new ArrayList() : hlsMediaPlaylist4.trailingParts;
        int i12 = 0;
        while (i12 < size3) {
            HlsMediaPlaylist.Part part2 = hlsMediaPlaylist4.trailingParts.get(i12);
            if (part2 != null) {
                HlsMediaPlaylist.Segment segment7 = part2.initializationSegment;
                segmentFactory = segmentFactory5;
                i = size3;
                list = list7;
                i2 = i12;
                arrayList3.add(new HlsMediaPlaylist.Part(part2.url, segment7 != null ? segmentFactory5.GetSegment(segment7, str3) : null, part2.durationUs, part2.relativeDiscontinuitySequence, part2.relativeStartTimeUs, part2.drmInitData, str3, part2.encryptionIV, part2.byteRangeOffset, part2.byteRangeLength, part2.hasGapTag, part2.isIndependent, part2.isPreload));
            } else {
                segmentFactory = segmentFactory5;
                list = list7;
                i = size3;
                i2 = i12;
            }
            i12 = i2 + 1;
            segmentFactory5 = segmentFactory;
            size3 = i;
            list7 = list;
        }
        return new HlsMediaPlaylist(hlsMediaPlaylist4.playlistType, hlsMediaPlaylist4.baseUri, hlsMediaPlaylist4.tags, hlsMediaPlaylist4.startOffsetUs, hlsMediaPlaylist4.preciseStart, hlsMediaPlaylist4.startTimeUs, hlsMediaPlaylist4.hasDiscontinuitySequence, hlsMediaPlaylist4.discontinuitySequence, hlsMediaPlaylist4.mediaSequence, hlsMediaPlaylist4.version, hlsMediaPlaylist4.targetDurationUs, hlsMediaPlaylist4.partTargetDurationUs, hlsMediaPlaylist4.hasIndependentSegments, hlsMediaPlaylist4.hasEndTag, hlsMediaPlaylist4.hasProgramDateTime, hlsMediaPlaylist4.protectionSchemes, list7, arrayList3, hlsMediaPlaylist4.serverControl, hlsMediaPlaylist4.renditionReports);
    }
}
