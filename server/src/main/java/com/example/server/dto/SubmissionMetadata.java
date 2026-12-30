package com.example.server.dto;

import com.example.server.entity.MediaFile;
import lombok.Getter;
import lombok.Setter;

/** Minimal projection for authorizing an analysis submission and checking for a result. */
@Getter
@Setter
public class SubmissionMetadata extends MediaFile {
  private boolean resultPresent;
}
