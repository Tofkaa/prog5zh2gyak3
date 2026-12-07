export interface TourDto {
  id: number;
  name: string;
  distanceKm: number;
}

export interface SaveTourRequest {
  name: string;
  distanceKm: number;
}
