{{/* fruit-platform.fullname */}}
{{- define "fruit-platform.fullname" -}}
{{- if .Values.fullnameOverride }}
  {{- .Values.fullnameOverride | trunc 63 | trimSuffix "-" }}
{{- else }}
  {{- $name := default .Chart.Name .Values.nameOverride }}
  {{- printf "%s-%s" .Release.Name $name | trunc 63 | trimSuffix "-" }}
{{- end }}
{{- end }}

{{/* fruit-platform.name */}}
{{- define "fruit-platform.name" -}}
{{- default .Chart.Name .Values.nameOverride | trunc 63 | trimSuffix "-" }}
{{- end }}

{{/* fruit-platform.chart */}}
{{- define "fruit-platform.chart" -}}
{{- printf "%s-%s" .Chart.Name .Chart.Version | replace "+" "_" | trunc 63 | trimSuffix "-" }}
{{- end }}

{{/* fruit-platform.labels */}}
{{- define "fruit-platform.labels" -}}
helm.sh/chart: {{ include "fruit-platform.chart" . }}
{{ include "fruit-platform.selectorLabels" . }}
{{- if .Chart.AppVersion }}
app.kubernetes.io/version: {{ .Chart.AppVersion | quote }}
{{- end }}
app.kubernetes.io/managed-by: {{ .Release.Service }}
{{- end }}

{{/* fruit-platform.selectorLabels */}}
{{- define "fruit-platform.selectorLabels" -}}
app.kubernetes.io/name: {{ include "fruit-platform.name" . }}
helm.sh/release: {{ .Release.Name }}
{{- end }}

{{/* fruit-platform.serviceImage */}}
{{- define "fruit-platform.serviceImage" -}}
{{- printf "%s/%s/fruit-%s:%s" .Values.global.imageRegistry .Release.Name .Image .Values.global.imageTag }}
{{- end }}
