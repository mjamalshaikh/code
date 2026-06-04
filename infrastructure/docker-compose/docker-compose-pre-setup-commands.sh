# before running docker compose commands make sure to create the required external networks if they don't exist already, otherwise docker compose will throw an error and fail to start the containers, also if the network already exists it will not be recreated and the existing one will be used so it's safe to run these commands multiple times without worrying about data loss or configuration issues.
docker network create internal_network
docker network create public_network

# if already exist detatch the network 
docker compose up -d