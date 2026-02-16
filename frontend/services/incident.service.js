app.factory("IncidentService", function($http) {

    var BASE_URL = "http://localhost:8080/api/incidents";

    return {

        getIncidents: function(params) {
            return $http.get(BASE_URL, { params: params });
        },

        getById: function(id) {
            return $http.get(BASE_URL + "/" + id);
        },

        create: function(data) {
            return $http.post(BASE_URL, data);
        },

        update: function(id, data) {
            return $http.patch(BASE_URL + "/" + id, data);
        }

    };

});
