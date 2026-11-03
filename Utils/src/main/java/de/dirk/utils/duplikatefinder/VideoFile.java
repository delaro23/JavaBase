package de.dirk.utils.duplikatefinder;

import java.io.File;
import java.nio.file.Path;
import java.util.Objects;

public class VideoFile  {

  private Path _path;
  private File _file;
  private String _videoId;

  public VideoFile(Path pfad) {
    _path = pfad;
    _file = new File(_path.toAbsolutePath().toString());
    _videoId = getVideoId(_file.getName());
  }

  private String getVideoId(String videoname) {
    if (videoname.contains("[") && videoname.contains("]")) {
      return videoname.substring(videoname.indexOf("[")+1, videoname.indexOf("]"));
    }
    return null;
  }

  public boolean hasSameVideoId(VideoFile other) {
    if (this._videoId == null || other._videoId == null) return false;
    return this._videoId.equals(other._videoId);
  }

  public boolean isSimilar(VideoFile other) {
    return Math.abs(this._file.length() - other._file.length()) < 500;
  }

  public String getPfad() {
    return this._path.toString();
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    VideoFile videoFile = (VideoFile) o;
    return Objects.equals(_path, videoFile._path) && Objects.equals(_file, videoFile._file) && Objects.equals(_videoId, videoFile._videoId);
  }

  @Override
  public int hashCode() {
    return Objects.hash(_path, _file, _videoId);
  }
}
